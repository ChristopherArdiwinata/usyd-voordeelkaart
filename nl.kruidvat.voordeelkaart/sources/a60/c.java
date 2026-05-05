package a60;

import u60.b;

/* JADX INFO: loaded from: classes5.dex */
class c implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f901a;

    public c(boolean z11) {
        this.f901a = z11;
    }

    @Override // u60.b.c
    public Iterable a(Object obj) {
        return e.j(this.f901a, (p40.b) obj);
    }
}
