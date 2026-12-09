# Перевірка REST API та обробки помилок 404 / 400 (Заняття 1.4)

## 1. Отримати перелік спорядження (200 OK)
```bash
curl -i http://localhost:8080/api/gear
```

## 2. Неіснуючий ID — глобальний обробник помилок (404 Not Found + ErrorResponse)
```bash
curl -i http://localhost:8080/api/gear/999
```

## 3. Невалідне тіло запиту — порожній title, порожня category, від'ємна price (400 Bad Request + ErrorResponse)
```bash
curl -i -X POST http://localhost:8080/api/gear \
  -H "Content-Type: application/json" \
  -d '{
    "title": "",
    "brand": "Nike",
    "category": "",
    "price": -150.00
  }'
```

## 4. Коректне створення товару (201 Created)
```bash
curl -i -X POST http://localhost:8080/api/gear \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Hoka Clifton 9",
    "brand": "Hoka",
    "category": "Бігові кросівки",
    "price": 6490.00,
    "description": "Легкі тренувальні кросівки.",
    "previewImageUrl": "/images/hoka-clifton9.jpg",
    "galleryUrls": ["/images/hoka-clifton9.jpg"],
    "specifications": [
      {"title": "Вага", "value": "248 г"}
    ]
  }'
```
