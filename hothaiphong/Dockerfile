# --- GIAI ĐOẠN 1: BUILD ---
FROM maven:3.9.11-eclipse-temurin-21 AS builder
WORKDIR /app
COPY . .
# Biên dịch code thành file .jar (bỏ qua chạy thử test để build nhanh)
RUN mvn package -DskipTests

# --- GIAI ĐOẠN 2: RUN ---
FROM eclipse-temurin:21-jre
WORKDIR /app
# Copy file .jar từ giai đoạn build sang
COPY --from=builder /app/target/*.jar app.jar
# Mở port 8080
EXPOSE 8080
# Chạy ứng dụng
CMD ["java", "-jar", "app.jar"]