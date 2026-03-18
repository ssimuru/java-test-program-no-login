CREATE TABLE IF NOT EXISTS file_info (
    id                 BIGINT          NOT NULL AUTO_INCREMENT,
    original_file_name VARCHAR(500)    NOT NULL,
    stored_file_name   VARCHAR(500)    NOT NULL,
    stored_path        VARCHAR(1000)   NOT NULL,
    file_size          BIGINT          NOT NULL DEFAULT 0,
    used_model         VARCHAR(200),
    validation_date    DATE,
    validation_result  VARCHAR(500),
    remarks            CLOB,
    created_at         TIMESTAMP       NOT NULL DEFAULT NOW(),
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS server_info (
    id          BIGINT        NOT NULL AUTO_INCREMENT,
    server_name VARCHAR(200)  NOT NULL,
    host        VARCHAR(500)  NOT NULL,
    port        INT           NOT NULL DEFAULT 22,
    username    VARCHAR(200)  NOT NULL,
    password    VARCHAR(500)  NOT NULL,
    remote_path VARCHAR(1000) NOT NULL,
    description VARCHAR(1000),
    created_at  TIMESTAMP     NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP     NOT NULL DEFAULT NOW(),
    PRIMARY KEY (id)
);
