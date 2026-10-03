CREATE INDEX IF NOT EXISTS idx_notifications_user_read ON notifications(user_id,read,created_at DESC);
CREATE INDEX IF NOT EXISTS idx_messages_conversation ON messages(conversation_id,created_at);
CREATE INDEX IF NOT EXISTS idx_emergency_created ON emergency_alerts(created_at DESC);
