# Kütüphane Yönetim Sistemi

Domain-Driven Design (DDD) ve Onion Architecture kullanılarak geliştirilmiş bir kütüphane sistemi.

## Mimari Katmanlar

**Domain (İş Mantığı)**: Loan, Member modelleri ve kuralları  
**Application (Uygulama)**: Servisler ve DTO'lar  
**Infrastructure (Altyapı)**: Veritabanı ve repository'ler  
**Presentation (Sunum)**: REST API endpoint'leri

## Özellikler

- Kitap ödünç alma/iade işlemleri
- Üye yönetimi
- Maksimum 3 aktif ödünç limiti
- 2 kez süre uzatma hakkı
- Otomatik gecikme takibi
- H2 veritabanı ile çalışır

## API Kullanımı

**Ödünç İşlemleri:**
- `POST /api/loans` - Yeni ödünç talebi
- `GET /api/loans` - Tüm ödünçleri listele
- `GET /api/loans/{id}` - Ödünç detayı
- `PUT /api/loans/{id}/approve` - Onayla
- `PUT /api/loans/{id}/activate` - Aktifleştir
- `PUT /api/loans/{id}/return` - İade et
- `PUT /api/loans/{id}/extend?days=7` - Süre uzat
- `POST /api/loans/process-overdue` - Gecikmiş ödünçleri işle

**Üye İşlemleri:**
- `GET /api/members` - Üyeleri listele
- `GET /api/members/{id}` - Üye detayı
- `GET /api/members/active` - Aktif üyeleri listele

