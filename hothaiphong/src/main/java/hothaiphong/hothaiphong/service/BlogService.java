package hothaiphong.hothaiphong.service;

import hothaiphong.hothaiphong.model.BlogPost;
import hothaiphong.hothaiphong.model.Certification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {

    private final List<BlogPost> posts = new ArrayList<>();
    private final List<Certification> certifications = new ArrayList<>();

    public BlogService() {
        // Blog posts data từ trang gốc
        posts.add(new BlogPost(1, "Hành Trình Chinh Phục Java: Những Điều Năm 4 Mới 'Ngộ' Ra",
                "Chia sẻ những bài học quý giá trên hành trình học Java từ góc nhìn của sinh viên năm cuối.",
                "Java", "2025-03-01", "/posts/1", "5 phút"));
        posts.add(new BlogPost(2, "Project Diary: Tôi Đã Xây Dựng App Quản Lý Chi Tiêu Như Thế Nào?",
                "Hành trình xây dựng ứng dụng quản lý tài chính cá nhân từ ý tưởng đến sản phẩm hoàn chỉnh.",
                "Project", "2025-02-20", "/posts/2", "8 phút"));
        posts.add(new BlogPost(3, "Java OOP Phần 2: Đừng Lặp Lại Chính Mình (Inheritance)",
                "Tìm hiểu về kế thừa trong Java OOP - nguyên lý DRY và cách áp dụng hiệu quả.",
                "Java OOP", "2025-02-15", "/posts/3", "6 phút"));
        posts.add(new BlogPost(4, "Làm quen với Java: Hướng dẫn cho người mới bắt đầu",
                "Bài hướng dẫn toàn diện cho người mới bắt đầu học lập trình Java.",
                "Java", "2025-02-10", "/posts/4", "4 phút"));
        posts.add(new BlogPost(5, "Lịch sử & Tầm quan trọng của OOP: Tại sao nó thay đổi thế giới?",
                "Khám phá lịch sử phát triển của lập trình hướng đối tượng và tầm ảnh hưởng của nó.",
                "Java OOP", "2025-02-05", "/posts/5", "7 phút"));
        posts.add(new BlogPost(6, "Java Phần 5: Mảng (Arrays) - Quản Lý Danh Sách",
                "Hướng dẫn chi tiết về mảng trong Java - cách khai báo, khởi tạo và thao tác với mảng.",
                "Java", "2025-01-28", "/posts/6", "5 phút"));
        posts.add(new BlogPost(7, "Java Phần 4: Vòng Lặp For và While",
                "Tìm hiểu về các vòng lặp cơ bản trong Java và cách sử dụng hiệu quả.",
                "Java", "2025-01-20", "/posts/7", "4 phút"));
        posts.add(new BlogPost(8, "Java OOP Phần 4: Tư Duy Của Kiến Trúc Sư (Abstraction)",
                "Khám phá tính trừu tượng trong OOP - tư duy thiết kế hệ thống từ kiến trúc sư phần mềm.",
                "Java OOP", "2025-01-15", "/posts/8", "6 phút"));

        // Certifications
        certifications.add(new Certification(1, "Intro to Cybersecurity",
                "Kiến thức nền tảng về an toàn thông tin, nhận biết mối đe dọa.",
                "https://www.credly.com/badges/e6c363dc-b4da-48b3-8036-a837ef5dc036/public_url", "🛡️"));
        certifications.add(new Certification(2, "Networking Basics",
                "Kỹ năng nền tảng hạ tầng mạng IPv4/IPv6, Ethernet.",
                "https://www.credly.com/badges/21c7bead-1979-4add-b0e8-73c55e7c38fe/public_url", "🌐"));
        certifications.add(new Certification(3, "JavaScript Essentials 1",
                "Lập trình căn bản: Cú pháp cốt lõi, biến, vòng lặp.",
                "https://www.credly.com/badges/deb72ce2-9163-4e67-bab4-0dd8ab60de5b/public_url", "⚡"));
        certifications.add(new Certification(4, "JavaScript Essentials 2",
                "Lập trình nâng cao: OOP, Async, JSON.",
                "https://www.credly.com/badges/deb72ce2-9163-4e67-bab4-0dd8ab60de5b/public_url", "🚀"));
    }

    public List<BlogPost> getAllPosts() {
        return posts;
    }

    public List<BlogPost> getRecentPosts(int limit) {
        return posts.stream().limit(limit).toList();
    }

    public BlogPost getPostById(int id) {
        return posts.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public List<Certification> getAllCertifications() {
        return certifications;
    }

    public int getTotalPosts() {
        return posts.size();
    }
}
