-- Запускать в postgres database
CREATE USER postgres_exporter WITH PASSWORD 'exporter';
ALTER USER postgres_exporter SET SEARCH_PATH TO postgres,pg_catalog;

GRANT CONNECT ON DATABASE postgres TO postgres_exporter;
GRANT SELECT ON pg_stat_database TO postgres_exporter;
GRANT pg_monitor TO postgres_exporter;