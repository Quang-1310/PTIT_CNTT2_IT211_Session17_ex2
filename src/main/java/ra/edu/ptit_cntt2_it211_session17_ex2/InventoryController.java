package ra.edu.ptit_cntt2_it211_session17_ex2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @GetMapping("/get-test-token")
    public String getTestToken(@RequestParam String username) {
        return tokenProvider.generateToken(username);
    }

    @PostMapping("/products")
    public String addProduct() {
        return "Thêm sản phẩm vào kho thành công! (JWT Hợp lệ)";
    }
}
