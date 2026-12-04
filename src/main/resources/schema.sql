-- 再実行用(開発中のみ使用。不要ならこのブロックは削除)
-- DROP TABLE IF EXISTS favorites;
-- DROP TABLE IF EXISTS recipe_tags;
-- DROP TABLE IF EXISTS tags;
-- DROP TABLE IF EXISTS recipe_steps;
-- DROP TABLE IF EXISTS recipe_ingredients;
-- DROP TABLE IF EXISTS ingredients;
-- DROP TABLE IF EXISTS recipes;
-- DROP TABLE IF EXISTS categories;
-- DROP TABLE IF EXISTS users;

-- -----------------------------------------------------
-- users: ユーザー情報
-- -----------------------------------------------------
CREATE TABLE users (
                       id        BIGSERIAL    PRIMARY KEY,
                       username  VARCHAR(50)  NOT NULL UNIQUE,
                       email     VARCHAR(255) NOT NULL UNIQUE,
                       password  VARCHAR(255) NOT NULL
);

-- -----------------------------------------------------
-- categories: カテゴリ(サラダ、肉料理など)
-- -----------------------------------------------------
CREATE TABLE categories (
                            id    BIGSERIAL    PRIMARY KEY,
                            name  VARCHAR(50)  NOT NULL UNIQUE
);

-- -----------------------------------------------------
-- recipes: レシピ情報
-- -----------------------------------------------------
CREATE TABLE recipes (
                         id           BIGSERIAL    PRIMARY KEY,
                         user_id      BIGINT       NOT NULL REFERENCES users(id),
                         category_id  BIGINT       NOT NULL REFERENCES categories(id),
                         name         VARCHAR(100) NOT NULL,
                         servings     INTEGER      NOT NULL CHECK (servings > 0),  -- 何人前か
                         description  TEXT,                                        -- 詳細
                         memo         TEXT,                                        -- 作るときのコツなど
                         image_path   VARCHAR(255),                           -- 当面はNULL
                         created_at   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- -----------------------------------------------------
-- ingredients: 材料マスタ
-- -----------------------------------------------------
CREATE TABLE ingredients (
                             id    BIGSERIAL    PRIMARY KEY,
                             name  VARCHAR(100) NOT NULL UNIQUE
);

-- -----------------------------------------------------
-- recipe_ingredients: レシピと材料の関連(分量を保持)
-- -----------------------------------------------------
CREATE TABLE recipe_ingredients (
                                    id             BIGSERIAL    PRIMARY KEY,
                                    recipe_id      BIGINT       NOT NULL REFERENCES recipes(id) ON DELETE CASCADE,
                                    ingredient_id  BIGINT       NOT NULL REFERENCES ingredients(id),
                                    amount         VARCHAR(50)  NOT NULL,   -- 例: 「2個」「大さじ1」「適量」
                                    UNIQUE (recipe_id, ingredient_id)       -- 同じ材料の二重登録を防止
);

-- -----------------------------------------------------
-- recipe_steps: 調理手順
-- -----------------------------------------------------
CREATE TABLE recipe_steps (
                              id           BIGSERIAL    PRIMARY KEY,
                              recipe_id    BIGINT       NOT NULL REFERENCES recipes(id) ON DELETE CASCADE,
                              step_order   INTEGER      NOT NULL CHECK (step_order > 0),  -- 何番目の手順か
                              description  TEXT         NOT NULL,
                              image_path   VARCHAR(255),                                  -- 当面はNULLで運用
                              UNIQUE (recipe_id, step_order)
);

-- -----------------------------------------------------
-- tags: タグ情報(名前は正規化した値で保存)
-- -----------------------------------------------------
CREATE TABLE tags (
                      id          BIGSERIAL    PRIMARY KEY,
                      name        VARCHAR(20)  NOT NULL UNIQUE,  -- 1タグ20文字までの例
                      created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- -----------------------------------------------------
-- recipe_tags: レシピとタグの関連(複合主キー)
-- -----------------------------------------------------
CREATE TABLE recipe_tags (
                             recipe_id  BIGINT NOT NULL REFERENCES recipes(id) ON DELETE CASCADE,
                             tag_id     BIGINT NOT NULL REFERENCES tags(id)    ON DELETE CASCADE,
                             PRIMARY KEY (recipe_id, tag_id)
);

-- -----------------------------------------------------
-- favorites: お気に入り(複合主キーで重複登録を防止)
-- -----------------------------------------------------
CREATE TABLE favorites (
                           user_id     BIGINT    NOT NULL REFERENCES users(id)   ON DELETE CASCADE,
                           recipe_id   BIGINT    NOT NULL REFERENCES recipes(id) ON DELETE CASCADE,
                           created_at  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           PRIMARY KEY (user_id, recipe_id)
);
