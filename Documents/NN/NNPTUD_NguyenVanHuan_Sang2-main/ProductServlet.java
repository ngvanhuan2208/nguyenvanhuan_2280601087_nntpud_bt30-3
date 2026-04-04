import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class ProductServlet {
    private static ProductManager productManager;

    public static void main(String[] args) throws IOException {
        productManager = new ProductManager();
        
        
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        
        server.createContext("/", new HomeHandler());
        server.createContext("/products", new ProductsHandler());
        server.createContext("/styles.css", new CSSHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("Server is running at: http://localhost:8080");
        System.out.println("Open browser and navigate to: http://localhost:8080");
    }
    static class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateHTML();
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.getBytes(StandardCharsets.UTF_8).length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes(StandardCharsets.UTF_8));
            os.close();
        }
    }
    static class ProductsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            StringBuilder response = new StringBuilder();
            for (Product product : productManager.getProducts()) {
                response.append(product.toString()).append("\n");
            }
            
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.toString().getBytes(StandardCharsets.UTF_8).length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.toString().getBytes(StandardCharsets.UTF_8));
            os.close();
        }
    }
    static class CSSHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String css = generateCSS();
            exchange.getResponseHeaders().set("Content-Type", "text/css; charset=UTF-8");
            exchange.sendResponseHeaders(200, css.getBytes(StandardCharsets.UTF_8).length);
            OutputStream os = exchange.getResponseBody();
            os.write(css.getBytes(StandardCharsets.UTF_8));
            os.close();
        }
    }
    private static String generateHTML() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"vi\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>Quản Lý Sản Phẩm</title>\n");
        html.append("    <link rel=\"stylesheet\" href=\"/styles.css\">\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h1>HỆ THỐNG QUẢN LÝ SẢN PHẨM</h1>\n");
        // Câu 2
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Danh Sách Tất Cả Sản Phẩm</h2>\n");
        html.append("            <table>\n");
        html.append("                <thead>\n");
        html.append("                    <tr>\n");
        html.append("                        <th>ID</th><th>Tên</th><th>Giá</th><th>Số lượng</th><th>Danh mục</th><th>Trạng thái</th><th>Giá trị kho</th>\n");
        html.append("                    </tr>\n");
        html.append("                </thead>\n");
        html.append("                <tbody>\n");
        for (Product product : productManager.getProducts()) {
            html.append("                    ").append(product.toHtmlRow()).append("\n");
        }
        html.append("                </tbody>\n");
        html.append("            </table>\n");
        html.append("        </section>\n");
        // Câu 3
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Danh Sách Tên và Giá</h2>\n");
        html.append("            <ul class=\"product-list\">\n");
        for (String item : productManager.getNameAndPriceList()) {
            html.append("                <li>").append(item).append("</li>\n");
        }
        html.append("            </ul>\n");
        html.append("        </section>\n");
        html.append(generateOtherSections());
        
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        return html.toString();
    }

    private static String generateOtherSections() {
        StringBuilder html = new StringBuilder();
        // Câu 4
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Sản Phẩm Còn Hàng (quantity > 0)</h2>\n");
        html.append("            <table>\n");
        html.append("                <thead>\n");
        html.append("                    <tr><th>ID</th><th>Tên</th><th>Giá</th><th>Số lượng</th><th>Danh mục</th></tr>\n");
        html.append("                </thead>\n");
        html.append("                <tbody>\n");
        for (Product product : productManager.getInStockProducts()) {
            html.append("                    <tr><td>").append(product.getId()).append("</td>");
            html.append("<td>").append(product.getName()).append("</td>");
            html.append("<td>").append(String.format("%,.0f", product.getPrice())).append(" VNĐ</td>");
            html.append("<td>").append(product.getQuantity()).append("</td>");
            html.append("<td>").append(product.getCategory()).append("</td></tr>\n");
        }
        html.append("                </tbody>\n");
        html.append("            </table>\n");
        html.append("        </section>\n");

        // Câu 5
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Có Sản Phẩm Giá Trên 30 Triệu?</h2>\n");
        html.append("            <div class=\"result-box\">\n");
        html.append("                <p class=\"").append(productManager.hasExpensiveProduct() ? "yes" : "no").append("\">");
        html.append(productManager.hasExpensiveProduct() ? "✓ CÓ" : "✗ KHÔNG").append("</p>\n");
        html.append("            </div>\n");
        html.append("        </section>\n");

        // Câu 6
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Tất Cả Accessories Đang Bán?</h2>\n");
        html.append("            <div class=\"result-box\">\n");
        html.append("                <p class=\"").append(productManager.areAllAccessoriesAvailable() ? "yes" : "no").append("\">");
        html.append(productManager.areAllAccessoriesAvailable() ? "✓ CÓ" : "✗ KHÔNG").append("</p>\n");
        html.append("            </div>\n");
        html.append("        </section>\n");

        // Câu 7
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Tổng Giá Trị Kho Hàng</h2>\n");
        html.append("            <div class=\"result-box total-value\">\n");
        html.append("                <p>").append(String.format("%,.0f", productManager.getTotalInventoryValue())).append(" VNĐ</p>\n");
        html.append("            </div>\n");
        html.append("        </section>\n");
        // Câu 8
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Tên - Danh Mục - Trạng Thái</h2>\n");
        html.append("            <ul class=\"product-list\">\n");
        for (String detail : productManager.getProductDetails()) {
            html.append("                <li>").append(detail).append("</li>\n");
        }
        html.append("            </ul>\n");
        html.append("        </section>\n");
        // Câu 9
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Thuộc Tính Sản Phẩm</h2>\n");
        html.append("            <ul class=\"product-list\">\n");
        for (String prop : productManager.getProductProperties()) {
            html.append("                <li>").append(prop).append("</li>\n");
        }
        html.append("            </ul>\n");
        html.append("        </section>\n");
        // Câu 10
        html.append("        <section class=\"section\">\n");
        html.append("            <h2>Sản Phẩm Đang Bán và Còn Hàng</h2>\n");
        html.append("            <ul class=\"product-list\">\n");
        for (String name : productManager.getAvailableAndInStockProductNames()) {
            html.append("                <li>").append(name).append("</li>\n");
        }
        html.append("            </ul>\n");
        html.append("        </section>\n");

        return html.toString();
    }
    private static String generateCSS() {
        return "* { margin: 0; padding: 0; box-sizing: border-box; }\n" +
                "body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #1e3a8a 0%, #1e40af 100%); padding: 20px; }\n" +
                ".container { max-width: 1200px; margin: 0 auto; background: white; border-radius: 15px; padding: 30px; box-shadow: 0 10px 40px rgba(0,0,0,0.2); }\n" +
                "h1 { text-align: center; color: #333; margin-bottom: 30px; font-size: 2.5em; text-shadow: 2px 2px 4px rgba(0,0,0,0.1); }\n" +
                "h2 { color: #1e40af; margin-bottom: 15px; padding-bottom: 10px; border-bottom: 3px solid #1e40af; }\n" +
                ".section { margin-bottom: 40px; padding: 20px; background: #f8f9fa; border-radius: 10px; }\n" +
                "table { width: 100%; border-collapse: collapse; margin-top: 15px; background: white; border-radius: 8px; overflow: hidden; }\n" +
                "th { background: #1e40af; color: white; padding: 12px; text-align: left; font-weight: 600; }\n" +
                "td { padding: 10px; border-bottom: 1px solid #e0e0e0; }\n" +
                "tr:hover { background: #f0f0f0; }\n" +
                ".product-list { list-style: none; }\n" +
                ".product-list li { padding: 10px; margin: 5px 0; background: white; border-left: 4px solid #1e40af; border-radius: 5px; }\n" +
                ".result-box { text-align: center; padding: 20px; background: white; border-radius: 10px; margin-top: 15px; }\n" +
                ".result-box p { font-size: 1.5em; font-weight: bold; }\n" +
                ".yes { color: #28a745; }\n" +
                ".no { color: #dc3545; }\n" +
                ".total-value p { color: #1e40af; font-size: 2em; }\n";
    }
}

