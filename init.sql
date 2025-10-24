DROP INDEX IF EXISTS spring_ai_vector_index;
DROP TABLE IF EXISTS vector_store;

CREATE TABLE vector_store (
    id UUID NOT NULL DEFAULT uuid_generate_v4(),
    content TEXT,
    metadata JSON,
    embedding VECTOR(384),
    CONSTRAINT vector_store_pkey PRIMARY KEY (id)
);

CREATE INDEX spring_ai_vector_index
    ON vector_store USING hnsw (embedding vector_cosine_ops);