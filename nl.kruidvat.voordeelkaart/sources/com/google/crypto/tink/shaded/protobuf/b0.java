package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes4.dex */
public class b0 extends c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0 f18716f;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, b0> f18717a;

        public b0 a() {
            return this.f18717a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f18717a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            b0 value = this.f18717a.getValue();
            if (value == null) {
                return null;
            }
            return value.f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof p0) {
                return this.f18717a.getValue().d((p0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, b0> entry) {
            this.f18717a = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f18718a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f18718a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f18718a.next();
            return next.getValue() instanceof b0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18718a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f18718a.remove();
        }
    }

    public boolean equals(Object obj) {
        return f().equals(obj);
    }

    public p0 f() {
        return c(this.f18716f);
    }

    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f().toString();
    }
}
