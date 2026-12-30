# Product Inventory API (Spring Boot + MySQL)

## Run
1. Install JDK 17+, Maven, MySQL.
2. Edit `src/main/resources/application.properties` (username/password).
3. `mvn spring-boot:run`  -> http://localhost:8080

The `shop_db` database and `products` table are created automatically.

## Test with curl
curl -i -X POST localhost:8080/api/products -H "Content-Type: application/json" \
  -d '{"name":"Pen","description":"Blue","price":10.5,"quantity":100,"category":"Stationery"}'
curl -i localhost:8080/api/products
curl -i localhost:8080/api/products/1
curl -i -X PUT localhost:8080/api/products/1 -H "Content-Type: application/json" \
  -d '{"name":"Pen","price":12,"quantity":90,"category":"Stationery","active":true}'
curl -i localhost:8080/api/products/category/stationery
curl -i -X DELETE localhost:8080/api/products/1
curl -i localhost:8080/api/products/999                      # 404
curl -i -X POST localhost:8080/api/products -H "Content-Type: application/json" \
  -d '{"name":"","price":0,"quantity":-1}'                   # 400
