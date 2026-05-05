package org.jsoup.parser;

/* JADX INFO: compiled from: ParseSettings.java */
/* JADX INFO: loaded from: classes6.dex */
public class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f58933c = new q(false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f58934d = new q(true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f58935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f58936b;

    public q(boolean z11, boolean z12) {
        this.f58935a = z11;
        this.f58936b = z12;
    }

    static String a(String str) {
        return aj0.f.b(str);
    }

    public String b(String str) {
        String strTrim = str.trim();
        return !this.f58936b ? aj0.f.a(strTrim) : strTrim;
    }

    void c(org.jsoup.nodes.b bVar) {
        if (this.f58936b) {
            return;
        }
        bVar.F();
    }

    public String d(String str) {
        String strTrim = str.trim();
        return !this.f58935a ? aj0.f.a(strTrim) : strTrim;
    }

    public boolean e() {
        return this.f58936b;
    }

    public boolean f() {
        return this.f58935a;
    }

    q(q qVar) {
        this(qVar.f58935a, qVar.f58936b);
    }
}
