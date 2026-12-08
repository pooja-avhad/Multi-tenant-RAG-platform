import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface AdminDashboard {
  totalUsers: number;
  activeUsers: number;
  disabledUsers: number;
  totalAdmins: number;
  totalNormalUsers: number;
  totalDocuments: number;
  totalChatRecords: number;
}

export interface AdminUser {
  id: number;
  name: string;
  email: string;
  role: 'ADMIN' | 'USER';
  enabled: boolean;
  createdAt: string;
}

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  private http = inject(HttpClient);

  private apiUrl = 'http://localhost:8080/api/admin';

  getDashboard(): Observable<AdminDashboard> {
    return this.http.get<AdminDashboard>(
      `${this.apiUrl}/dashboard`
    );
  }

  getUsers(): Observable<AdminUser[]> {
    return this.http.get<AdminUser[]>(
      `${this.apiUrl}/users`
    );
  }

  getUserById(id: number): Observable<AdminUser> {
    return this.http.get<AdminUser>(
      `${this.apiUrl}/users/${id}`
    );
  }

  updateUserStatus(
    id: number,
    enabled: boolean
  ): Observable<AdminUser> {
    return this.http.patch<AdminUser>(
      `${this.apiUrl}/users/${id}/status`,
      { enabled }
    );
  }
}