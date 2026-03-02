import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  username = 'thilipmohan367@gmail.com';
  password = 'Login@123';
  errorMessage = '';

  constructor(private router: Router) {}

  login() {

    // Simple Hardcoded Login
    if (this.username === 'admin' && this.password === '1234') {

      localStorage.setItem('isLoggedIn', 'true');
      this.router.navigate(['/dashboard']);

    } else {
      this.errorMessage = 'Invalid Username or Password';
    }
  }
}
