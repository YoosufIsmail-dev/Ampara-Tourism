// auth-nav.js - Navbar-ல் Login/Logout பட்டன்களை தானாக சேர்க்கும்
document.addEventListener('DOMContentLoaded', () => {
  
    setTimeout(() => {
        const nav = document.getElementById('app-nav');
        
     
        if (!nav || document.getElementById('auth-nav-container')) return; 

        const token = localStorage.getItem('token'); 
        const authContainer = document.createElement('div');
        
        authContainer.id = 'auth-nav-container';
        authContainer.style.marginLeft = 'auto'; 
        authContainer.style.display = 'flex';
        authContainer.style.gap = '10px';
        authContainer.style.alignItems = 'center';
        authContainer.style.paddingRight = '15px';

        if (token) {
          
            authContainer.innerHTML = `
                <a href="/analytics.html" style="background: #28a745; color: white; padding: 8px 14px; border-radius: 6px; text-decoration: none; font-weight: 600; font-size: 13px;">Dashboard</a>
                <a href="#" id="global-logout-btn" style="background: #dc3545; color: white; padding: 8px 14px; border-radius: 6px; text-decoration: none; font-weight: 600; font-size: 13px;">Logout</a>
            `;
            nav.appendChild(authContainer);
            
            document.getElementById('global-logout-btn').onclick = (e) => {
                e.preventDefault();
                localStorage.removeItem('token');
                window.location.href = "/index.html";
            };
        } else {
           
            authContainer.innerHTML = `
                <a href="/auth.html" style="background: #007bff; color: white; padding: 8px 14px; border-radius: 6px; text-decoration: none; font-weight: 600; font-size: 13px;">Login</a>
                <a href="/auth.html" style="border: 1px solid #007bff; color: #007bff; padding: 8px 14px; border-radius: 6px; text-decoration: none; font-weight: 600; font-size: 13px;">Register</a>
            `;
            nav.appendChild(authContainer);
        }
    }, 300);
});