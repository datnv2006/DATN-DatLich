package org.example.datlich.securiry;

import lombok.RequiredArgsConstructor;
import org.example.datlich.entity.NhanVien;
import org.example.datlich.entity.TaiKhoan;
import org.example.datlich.repository.NhanVienRepository;
import org.example.datlich.repository.TaiKhoanRespository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final TaiKhoanRespository taiKhoanRepo;
    private final NhanVienRepository nhanVienRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        TaiKhoan tk = taiKhoanRepo.findByTenDangNhap(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản"));

        // lấy nhân viên theo tài khoản
        NhanVien nv = nhanVienRepo.findByTaiKhoan_Id(tk.getId());

        String role = "USER";

        if (nv != null && nv.getChucVu() != null) {
            role = nv.getChucVu().getTen_chuc_vu(); // ADMIN / THU_NGAN...
        }

        return new org.springframework.security.core.userdetails.User(
                tk.getTenDangNhap(),
                tk.getMatKhau(),
                List.of(new SimpleGrantedAuthority(role))
        );
    }

}
