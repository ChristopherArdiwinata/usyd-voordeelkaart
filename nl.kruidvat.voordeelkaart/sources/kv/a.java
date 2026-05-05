package kv;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f45626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f45627b;

    public T a() {
        return this.f45627b;
    }

    public Class<T> b() {
        return this.f45626a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f45626a, this.f45627b);
    }
}
