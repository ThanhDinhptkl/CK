package iuh.fit.se.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import iuh.fit.se.entities.CuaHang;
import iuh.fit.se.repositories.CuaHangRepository;
import iuh.fit.se.service.CuaHangService;

@Service
public class CuaHangServiceImpl implements CuaHangService {

	// Tiêm CuaHangRepository vào để sử dụng
	@Autowired
	private CuaHangRepository cuaHangRepository;

	// Triển khai phương thức save từ interface
	@Override
	public CuaHang save(CuaHang cuaHang) {
		return cuaHangRepository.save(cuaHang);
	}
}
