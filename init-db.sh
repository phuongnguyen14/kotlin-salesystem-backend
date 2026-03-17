#!/bin/bash
# Script này chạy tự động khi PostgreSQL container khởi động lần đầu
# Tạo thêm database admin_db (sales_db đã được tạo sẵn bởi POSTGRES_DB)

set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE DATABASE admin_db;
    GRANT ALL PRIVILEGES ON DATABASE admin_db TO $POSTGRES_USER;
EOSQL

echo "✅ Đã tạo database: admin_db"
