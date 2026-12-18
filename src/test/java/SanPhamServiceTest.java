import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }
    @Test
    void addSP_HL_SoLuong_1(){
        SanPham sanPham = new SanPham("SP1", "Tivi", 2020, 100000f, 1, "Dien Tu");
        assertTrue(sanPhamService.addSP(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_2(){
        SanPham sanPham = new SanPham("SP2", "Tivi", 2020, 100000f, 2, "Dien Tu");
        assertTrue(sanPhamService.addSP(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_199(){
        SanPham sanPham = new SanPham("SP3", "Tivi", 2020, 100000f, 199, "Dien Tu");
        assertTrue(sanPhamService.addSP(sanPham));
    }
    @Test
    void addSP_HL_SoLuong_200(){
        SanPham sanPham = new SanPham("SP4", "Tivi", 2020, 100000f, 200, "Dien Tu");
        assertTrue(sanPhamService.addSP(sanPham));
    }
    @Test
    void addSP_KHL_SoLuong_0(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSP(new SanPham("SP5", "Tivi", 2020, 100000f, 0, "Dien Tu")));
    }
    @Test
    void addSP_KHL_SoLuong_201(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSP(new SanPham("SP6", "Tivi", 2020, 100000f, 201, "Dien Tu")));
    }
    @Test
    void addSP_KHL_Ma_Da_Ton_Tai(){
        SanPham sanPham1 = new SanPham("SP7", "Tivi", 2020, 100000f, 200, "Dien Tu");
        assertTrue(sanPhamService.addSP(sanPham1));
        SanPham sanPham2 = new SanPham("SP7", "Tivi", 2020, 100000f, 200, "Dien Tu");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.addSP(sanPham2));
    }




}