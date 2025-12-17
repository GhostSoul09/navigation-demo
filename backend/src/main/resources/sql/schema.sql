-- Create Category Table
CREATE TABLE IF NOT EXISTS category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    icon VARCHAR(255)
);

-- Create Site Table
CREATE TABLE IF NOT EXISTS site (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    url VARCHAR(500) NOT NULL,
    icon VARCHAR(255),
    FOREIGN KEY (category_id) REFERENCES category(id)
);

-- Initial Data (Optional)
INSERT INTO category (name, icon) VALUES ('Development Tools', 'Tools');
INSERT INTO category (name, icon) VALUES ('Documentation', 'Document');

INSERT INTO site (category_id, title, description, url, icon) VALUES (1, 'GitHub', 'Code hosting platform', 'https://github.com', 'Platform');
INSERT INTO site (category_id, title, description, url, icon) VALUES (1, 'Stack Overflow', 'Q&A for developers', 'https://stackoverflow.com', 'QuestionFilled');
INSERT INTO site (category_id, title, description, url, icon) VALUES (2, 'Vue.js', 'The Progressive JavaScript Framework', 'https://vuejs.org', 'Document');
