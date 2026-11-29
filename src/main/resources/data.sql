-- Планы подписки
INSERT INTO subscription_plans (name, description, tier_level, price, duration_days, is_active)
SELECT 'Самостоятельный',
       'Доступ к видеоурокам и текстовым материалам курсов. Изучайте в своём темпе.',
       1, 990.00, 30, true
    WHERE NOT EXISTS (SELECT 1 FROM subscription_plans WHERE name = 'Самостоятельный');

INSERT INTO subscription_plans (name, description, tier_level, price, duration_days, is_active)
SELECT 'Продвинутый',
       'Всё из «Самостоятельного» + готовые планы тренировок и питания.',
       2, 2490.00, 30, true
    WHERE NOT EXISTS (SELECT 1 FROM subscription_plans WHERE name = 'Продвинутый');

INSERT INTO subscription_plans (name, description, tier_level, price, duration_days, is_active)
SELECT 'Персональный',
       'Всё из «Продвинутого» + личное ведение специалистом и обратная связь.',
       3, 6990.00, 30, true
    WHERE NOT EXISTS (SELECT 1 FROM subscription_plans WHERE name = 'Персональный');

-- Курсы
INSERT INTO courses (title, description, goal, is_published, created_at)
SELECT 'Набор массы: 8 недель',
       'Пошаговая программа для набора мышечной массы с акцентом на базовые упражнения.',
       'MUSCLE_GAIN', true, CURRENT_TIMESTAMP
    WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Набор массы: 8 недель');

INSERT INTO courses (title, description, goal, is_published, created_at)
SELECT 'Жиросжигание: 6 недель',
       'Комплексная программа снижения жировой массы без потери мышц.',
       'FAT_LOSS', true, CURRENT_TIMESTAMP
    WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title = 'Жиросжигание: 6 недель');

-- Модули курса «Набор массы»
INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Вводная лекция', 'Бесплатное знакомство с курсом', 'VIDEO',
       'https://example.com/intro', 1, 0
FROM courses c
WHERE c.title = 'Набор массы: 8 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Вводная лекция');

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Принципы гипертрофии', 'Основы роста мышц', 'TEXT',
       'https://example.com/text1', 2, 1
FROM courses c
WHERE c.title = 'Набор массы: 8 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Принципы гипертрофии');

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Готовый сплит на неделю', 'Шаблон тренировочной программы', 'PDF',
       'https://example.com/split', 3, 2
FROM courses c
WHERE c.title = 'Набор массы: 8 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Готовый сплит на неделю');

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Индивидуальная корректировка', 'Персональная работа с тренером', 'TEXT',
       'https://example.com/coach', 4, 3
FROM courses c
WHERE c.title = 'Набор массы: 8 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Индивидуальная корректировка');

-- Модули курса «Жиросжигание»
INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Вводная лекция', 'Бесплатное знакомство с курсом', 'VIDEO',
       'https://example.com/intro-fl', 1, 0
FROM courses c
WHERE c.title = 'Жиросжигание: 6 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Вводная лекция' AND course_id = c.id);

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Основы дефицита калорий', 'Как рассчитать норму', 'TEXT',
       'https://example.com/deficit', 2, 1
FROM courses c
WHERE c.title = 'Жиросжигание: 6 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Основы дефицита калорий');

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'План питания на месяц', 'Готовое меню', 'PDF',
       'https://example.com/mealplan', 3, 2
FROM courses c
WHERE c.title = 'Жиросжигание: 6 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'План питания на месяц');

INSERT INTO course_modules (course_id, title, description, content_type, content_url, order_index, required_tier)
SELECT c.id, 'Сопровождение тренером', 'Персональная работа', 'TEXT',
       'https://example.com/coach-fl', 4, 3
FROM courses c
WHERE c.title = 'Жиросжигание: 6 недель'
  AND NOT EXISTS (SELECT 1 FROM course_modules WHERE title = 'Сопровождение тренером');