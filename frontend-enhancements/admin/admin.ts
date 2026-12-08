import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { forkJoin } from 'rxjs';

import {
  AdminService,
  AdminDashboard,
  AdminUser
} from './admin.service';

@Component({
  selector: 'app-admin',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin.html',
  styleUrl: './admin.scss'
})
export class Admin implements OnInit {

  private adminService = inject(AdminService);

  statistics = signal<AdminDashboard | null>(null);

  users = signal<AdminUser[]>([]);

  isLoading = signal(false);

  updatingUserId = signal<number | null>(null);

  errorMessage = signal('');

  successMessage = signal('');

  searchTerm = signal('');

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {

    if (this.isLoading()) {
      return;
    }

    this.isLoading.set(true);
    this.errorMessage.set('');

    forkJoin({
      dashboard: this.adminService.getDashboard(),
      users: this.adminService.getUsers()
    }).subscribe({

      next: (response) => {

        this.statistics.set(response.dashboard);
        this.users.set(response.users);

        this.isLoading.set(false);
      },

      error: (error) => {

        this.isLoading.set(false);

        this.errorMessage.set(
          error.status === 403
            ? 'You do not have administrator access.'
            : 'Unable to load admin dashboard.'
        );
      }
    });
  }

  get filteredUsers(): AdminUser[] {

    const search = this.searchTerm()
      .trim()
      .toLowerCase();

    return this.users().filter(user =>

      user.name.toLowerCase().includes(search) ||

      user.email.toLowerCase().includes(search) ||

      user.role.toLowerCase().includes(search)
    );
  }

  toggleUserStatus(user: AdminUser): void {

    if (
      user.role === 'ADMIN' ||
      this.updatingUserId() !== null ||
      this.isLoading()
    ) {
      return;
    }

    const newStatus = !user.enabled;

    const action = newStatus ? 'enable' : 'disable';

    const confirmed = window.confirm(
      `Are you sure you want to ${action} ${user.name}'s account?`
    );

    if (!confirmed) {
      return;
    }

    this.updatingUserId.set(user.id);

    this.errorMessage.set('');
    this.successMessage.set('');

    this.adminService
      .updateUserStatus(user.id, newStatus)
      .subscribe({

        next: (updatedUser) => {

          this.users.update(users =>
            users.map(item =>
              item.id === updatedUser.id
                ? updatedUser
                : item
            )
          );

          this.updatingUserId.set(null);

          this.successMessage.set(
            `User account ${newStatus ? 'enabled' : 'disabled'} successfully.`
          );

          this.loadDashboard();
        },

        error: (error) => {

          this.updatingUserId.set(null);

          this.errorMessage.set(
            error.error?.message ||
            'Unable to update user status.'
          );
        }
      });
  }
}
