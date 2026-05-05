package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes4.dex */
public class g0 extends h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u0 f20320f;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, g0> f20321a;

        public g0 a() {
            return this.f20321a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f20321a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            g0 value = this.f20321a.getValue();
            if (value == null) {
                return null;
            }
            return value.f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof u0) {
                return this.f20321a.getValue().d((u0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, g0> entry) {
            this.f20321a = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f20322a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f20322a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f20322a.next();
            return next.getValue() instanceof g0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20322a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f20322a.remove();
        }
    }

    public boolean equals(Object obj) {
        return f().equals(obj);
    }

    public u0 f() {
        return c(this.f20320f);
    }

    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f().toString();
    }
}
