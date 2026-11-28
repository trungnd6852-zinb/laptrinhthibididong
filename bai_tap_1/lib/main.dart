import 'package:flutter/material.dart';

// =====================================================================
//  HÀM DÙNG CHUNG (Bài 2, dùng lại ở Bài 3)
// =====================================================================
String xepLoai(double diem) {
  if (diem < 0 || diem > 10) {
    return 'Không hợp lệ';
  } else if (diem >= 8.0) {
    return 'Giỏi';
  } else if (diem >= 6.5) {
    return 'Khá';
  } else if (diem >= 5.0) {
    return 'Trung bình';
  } else {
    return 'Yếu';
  }
}

Color mauChu(String xl) {
  if (xl == 'Giỏi') {
    return const Color(0xFF2E7D32);
  } else if (xl == 'Khá') {
    return const Color(0xFF1E4FB8);
  } else if (xl == 'Trung bình') {
    return const Color(0xFFB26A00);
  } else if (xl == 'Yếu') {
    return const Color(0xFFC62828);
  } else {
    return const Color(0xFF6B7280);
  }
}

Color mauNen(String xl) {
  if (xl == 'Giỏi') {
    return const Color(0xFFDFF3E1);
  } else if (xl == 'Khá') {
    return const Color(0xFFE0EAFB);
  } else if (xl == 'Trung bình') {
    return const Color(0xFFFFF0D6);
  } else if (xl == 'Yếu') {
    return const Color(0xFFFBE0E0);
  } else {
    return const Color(0xFFE8EAEE);
  }
}

// Hiện 9 thay vì 9.0, nhưng vẫn hiện 5.5
String hienDiem(double d) {
  if (d == d.truncateToDouble()) {
    return d.toInt().toString();
  }
  return d.toString();
}

const Color mauXanhDam = Color(0xFF2C4A7F);
const Color mauNenTrang = Color(0xFFF1F4F9);

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      debugShowCheckedModeBanner: false,
      home: Bai1Page(), // màn hình đầu tiên
    );
  }
}

// =====================================================================
//  BÀI 1: Danh sách sinh viên (for + nullable + ??)
//  Bấm vào một sinh viên -> sang Bài 2
// =====================================================================
class Student {
  final String name;
  final String? email;
  final String? phone;

  Student(this.name, this.email, this.phone);
}

class Bai1Page extends StatelessWidget {
  const Bai1Page({super.key});

  static final List<Student> students = [
    Student('Nguyễn Văn An', 'an@sv.edu.vn', '0901 234 567'),
    Student('Trần Thị Bình', null, '0912 888 999'),
    Student('Lê Minh Chi', 'chi@sv.edu.vn', null),
    Student('Phạm Quốc Dũng', null, null),
    Student('Võ Thanh Em', 'em@sv.edu.vn', '0933 111 222'),
  ];

  Widget buildInfoLine(String label, String? value) {
    final bool isMissing = value == null;
    return Text.rich(
      TextSpan(
        style: const TextStyle(fontSize: 12, color: Colors.black54),
        children: [
          TextSpan(text: '$label: '),
          TextSpan(
            text: value ?? 'Chưa cập nhật', // toán tử ??
            style: isMissing
                ? const TextStyle(
              color: Colors.red,
              fontStyle: FontStyle.italic,
            )
                : null,
          ),
        ],
      ),
    );
  }

  Widget buildStudentCard(BuildContext context, Student s) {
    return GestureDetector(
      // Bấm vào sinh viên -> chuyển sang màn hình Bài 2
      onTap: () {
        Navigator.push(
          context,
          MaterialPageRoute(builder: (context) => const Bai2Page()),
        );
      },
      child: Container(
        width: double.infinity,
        margin: const EdgeInsets.only(bottom: 10),
        padding: const EdgeInsets.all(12),
        decoration: BoxDecoration(
          color: Colors.white,
          borderRadius: BorderRadius.circular(10),
          border: Border.all(color: const Color(0xFFE3E7EE)),
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              s.name,
              style: const TextStyle(fontSize: 14, fontWeight: FontWeight.bold),
            ),
            const SizedBox(height: 4),
            buildInfoLine('Email', s.email),
            const SizedBox(height: 2),
            buildInfoLine('SĐT', s.phone),
          ],
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    int missingEmail = 0;
    for (final s in students) {
      if (s.email == null) {
        missingEmail++;
      }
    }

    return Scaffold(
      backgroundColor: mauNenTrang,
      appBar: AppBar(
        backgroundColor: mauXanhDam,
        foregroundColor: Colors.white,
        title: const Text(
          'Danh sách sinh viên',
          style: TextStyle(fontSize: 17, fontWeight: FontWeight.w600),
        ),
      ),
      body: Padding(
        padding: const EdgeInsets.all(12),
        child: Column(
          children: [
            for (final s in students) buildStudentCard(context, s),
            Container(
              width: double.infinity,
              padding: const EdgeInsets.symmetric(horizontal: 12, vertical: 12),
              decoration: BoxDecoration(
                color: const Color(0xFFDDE6F5),
                borderRadius: BorderRadius.circular(10),
              ),
              child: Row(
                mainAxisAlignment: MainAxisAlignment.spaceBetween,
                children: [
                  Text.rich(
                    TextSpan(
                      style: const TextStyle(fontSize: 12),
                      children: [
                        const TextSpan(text: 'Tổng: '),
                        TextSpan(
                          text: '${students.length} sinh viên',
                          style: const TextStyle(fontWeight: FontWeight.bold),
                        ),
                      ],
                    ),
                  ),
                  Text.rich(
                    TextSpan(
                      style: const TextStyle(fontSize: 12),
                      children: [
                        const TextSpan(text: 'Thiếu email: '),
                        TextSpan(
                          text: '$missingEmail',
                          style: const TextStyle(
                            color: Colors.red,
                            fontWeight: FontWeight.bold,
                          ),
                        ),
                      ],
                    ),
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}

// =====================================================================
//  BÀI 2: Xếp loại học lực (if / else)
//  Bấm vào màn hình -> sang Bài 3
// =====================================================================
class Bai2Page extends StatelessWidget {
  const Bai2Page({super.key});

  static const double diemTrungBinh = 8.5;
  static const List<double> kiemTra = [9, 7, 5.5, 3, 11];

  Widget buildChip(String xl) {
    return Container(
      padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 3),
      decoration: BoxDecoration(
        color: mauNen(xl),
        borderRadius: BorderRadius.circular(6),
      ),
      child: Text(
        xl,
        style: TextStyle(
          fontSize: 11,
          fontWeight: FontWeight.bold,
          color: mauChu(xl),
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    final String xl = xepLoai(diemTrungBinh);

    return Scaffold(
      backgroundColor: mauNenTrang,
      appBar: AppBar(
        backgroundColor: mauXanhDam,
        foregroundColor: Colors.white,
        title: const Text(
          'Xếp loại học lực',
          style: TextStyle(fontSize: 17, fontWeight: FontWeight.w600),
        ),
      ),
      // Bấm vào bất kỳ chỗ nào của màn hình -> sang Bài 3
      body: GestureDetector(
        behavior: HitTestBehavior.opaque,
        onTap: () {
          Navigator.push(
            context,
            MaterialPageRoute(builder: (context) => const Bai3Page()),
          );
        },
        child: Padding(
          padding: const EdgeInsets.all(14),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Container(
                width: double.infinity,
                padding: const EdgeInsets.all(14),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(12),
                  border: Border.all(color: const Color(0xFFE3E7EE)),
                ),
                child: Column(
                  children: [
                    const SizedBox(height: 6),
                    const Text(
                      'Điểm trung bình',
                      style: TextStyle(fontSize: 13, color: Colors.black54),
                    ),
                    Text(
                      hienDiem(diemTrungBinh),
                      style: const TextStyle(
                        fontSize: 48,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    const SizedBox(height: 8),
                    Container(
                      width: double.infinity,
                      padding: const EdgeInsets.symmetric(vertical: 12),
                      decoration: BoxDecoration(
                        color: mauNen(xl),
                        borderRadius: BorderRadius.circular(8),
                      ),
                      child: Text(
                        xl,
                        textAlign: TextAlign.center,
                        style: TextStyle(
                          fontSize: 20,
                          fontWeight: FontWeight.bold,
                          color: mauChu(xl),
                        ),
                      ),
                    ),
                  ],
                ),
              ),
              const SizedBox(height: 20),
              const Text(
                'KIỂM TRA THÊM',
                style: TextStyle(
                  fontSize: 12,
                  fontWeight: FontWeight.bold,
                  letterSpacing: 1,
                  color: Colors.black54,
                ),
              ),
              const SizedBox(height: 8),
              Container(
                width: double.infinity,
                padding: const EdgeInsets.symmetric(horizontal: 14),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(12),
                  border: Border.all(color: const Color(0xFFE3E7EE)),
                ),
                child: Column(
                  children: [
                    for (int i = 0; i < kiemTra.length; i++) ...[
                      Container(
                        padding: const EdgeInsets.symmetric(vertical: 12),
                        child: Row(
                          mainAxisAlignment: MainAxisAlignment.spaceBetween,
                          children: [
                            Text(
                              'Điểm ${hienDiem(kiemTra[i])}',
                              style: const TextStyle(fontSize: 13),
                            ),
                            buildChip(xepLoai(kiemTra[i])),
                          ],
                        ),
                      ),
                      if (i < kiemTra.length - 1)
                        Container(height: 1, color: const Color(0xFFEDEFF3)),
                    ],
                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

// =====================================================================
//  BÀI 3: Bảng điểm lớp (for + if + nullable)
// =====================================================================
class SinhVienDiem {
  final String name;
  final double? score;

  SinhVienDiem(this.name, this.score);
}

class Bai3Page extends StatelessWidget {
  const Bai3Page({super.key});

  static final List<SinhVienDiem> students = [
    SinhVienDiem('Nguyễn Văn An', 9.0),
    SinhVienDiem('Trần Thị Bình', 7.2),
    SinhVienDiem('Lê Minh Chi', null),
    SinhVienDiem('Phạm Quốc Dũng', 4.5),
    SinhVienDiem('Võ Thanh Em', 5.8),
  ];

  Widget buildStat(String label, String value) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        Text(
          label,
          style: const TextStyle(fontSize: 12, color: Colors.white70),
        ),
        const SizedBox(height: 4),
        Text(
          value,
          style: const TextStyle(
            fontSize: 18,
            fontWeight: FontWeight.bold,
            color: Colors.white,
          ),
        ),
      ],
    );
  }

  Widget buildStudentRow(SinhVienDiem s) {
    final double? diem = s.score;

    String xl;
    if (diem == null) {
      xl = 'Chưa có điểm';
    } else {
      xl = xepLoai(diem);
    }

    return Container(
      width: double.infinity,
      margin: const EdgeInsets.only(bottom: 8),
      padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 12),
      decoration: BoxDecoration(
        color: Colors.white,
        borderRadius: BorderRadius.circular(10),
        border: Border.all(color: const Color(0xFFE3E7EE)),
      ),
      child: Row(
        mainAxisAlignment: MainAxisAlignment.spaceBetween,
        children: [
          Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text(
                s.name,
                style: const TextStyle(
                  fontSize: 14,
                  fontWeight: FontWeight.w600,
                ),
              ),
              const SizedBox(height: 3),
              Text(
                xl,
                style: TextStyle(
                  fontSize: 12,
                  fontWeight: FontWeight.w600,
                  color: mauChu(xl),
                ),
              ),
            ],
          ),
          Text(
            diem == null ? '—' : diem.toStringAsFixed(1),
            style: TextStyle(
              fontSize: 22,
              fontWeight: FontWeight.bold,
              color: diem == null ? Colors.black38 : Colors.black87,
            ),
          ),
        ],
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    double tong = 0;
    int soCoDiem = 0;
    int soGioi = 0;
    int soChuaCoDiem = 0;
    double? caoNhat;

    for (final s in students) {
      final double? diem = s.score;
      if (diem == null) {
        soChuaCoDiem++;
      } else {
        tong += diem;
        soCoDiem++;
        if (diem >= 8.0) {
          soGioi++;
        }
        if (caoNhat == null || diem > caoNhat) {
          caoNhat = diem;
        }
      }
    }

    final double trungBinh = soCoDiem > 0 ? tong / soCoDiem : 0;

    return Scaffold(
      backgroundColor: mauNenTrang,
      appBar: AppBar(
        backgroundColor: mauXanhDam,
        foregroundColor: Colors.white,
        title: const Text(
          'Bảng điểm lớp',
          style: TextStyle(fontSize: 17, fontWeight: FontWeight.w600),
        ),
      ),
      body: Padding(
        padding: const EdgeInsets.all(14),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Container(
              width: double.infinity,
              padding: const EdgeInsets.all(16),
              decoration: BoxDecoration(
                color: mauXanhDam,
                borderRadius: BorderRadius.circular(14),
              ),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  const Text(
                    'Điểm trung bình lớp',
                    style: TextStyle(fontSize: 12, color: Colors.white70),
                  ),
                  Text(
                    trungBinh.toStringAsFixed(2),
                    style: const TextStyle(
                      fontSize: 40,
                      fontWeight: FontWeight.bold,
                      color: Colors.white,
                    ),
                  ),
                  const SizedBox(height: 10),
                  Container(height: 1, color: Colors.white24),
                  const SizedBox(height: 12),
                  Row(
                    mainAxisAlignment: MainAxisAlignment.spaceBetween,
                    children: [
                      buildStat('Giỏi', '$soGioi'),
                      buildStat('Chưa có điểm', '$soChuaCoDiem'),
                      buildStat(
                        'Cao nhất',
                        caoNhat == null ? '—' : caoNhat.toStringAsFixed(1),
                      ),
                    ],
                  ),
                ],
              ),
            ),
            const SizedBox(height: 18),
            Text(
              'DANH SÁCH · ${students.length} SINH VIÊN',
              style: const TextStyle(
                fontSize: 12,
                fontWeight: FontWeight.bold,
                letterSpacing: 1,
                color: Colors.black54,
              ),
            ),
            const SizedBox(height: 8),
            for (final s in students) buildStudentRow(s),
          ],
        ),
      ),
    );
  }
}
