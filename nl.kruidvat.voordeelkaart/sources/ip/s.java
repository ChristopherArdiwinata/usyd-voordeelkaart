package ip;

import java.io.Serializable;

/* JADX INFO: compiled from: NameTransformer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f39951a = new e();

    /* JADX INFO: compiled from: NameTransformer.java */
    static class a extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f39953c;

        a(String str, String str2) {
            this.f39952b = str;
            this.f39953c = str2;
        }

        @Override // ip.s
        public String c(String str) {
            return this.f39952b + str + this.f39953c;
        }

        public String toString() {
            return "[PreAndSuffixTransformer('" + this.f39952b + "','" + this.f39953c + "')]";
        }
    }

    /* JADX INFO: compiled from: NameTransformer.java */
    static class b extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39954b;

        b(String str) {
            this.f39954b = str;
        }

        @Override // ip.s
        public String c(String str) {
            return this.f39954b + str;
        }

        public String toString() {
            return "[PrefixTransformer('" + this.f39954b + "')]";
        }
    }

    /* JADX INFO: compiled from: NameTransformer.java */
    static class c extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39955b;

        c(String str) {
            this.f39955b = str;
        }

        @Override // ip.s
        public String c(String str) {
            return str + this.f39955b;
        }

        public String toString() {
            return "[SuffixTransformer('" + this.f39955b + "')]";
        }
    }

    /* JADX INFO: compiled from: NameTransformer.java */
    public static class d extends s implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final s f39956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final s f39957c;

        public d(s sVar, s sVar2) {
            this.f39956b = sVar;
            this.f39957c = sVar2;
        }

        @Override // ip.s
        public String c(String str) {
            return this.f39956b.c(this.f39957c.c(str));
        }

        public String toString() {
            return "[ChainedTransformer(" + this.f39956b + ", " + this.f39957c + ")]";
        }
    }

    protected s() {
    }

    public static s a(s sVar, s sVar2) {
        return new d(sVar, sVar2);
    }

    public static s b(String str, String str2) {
        boolean z11 = false;
        boolean z12 = (str == null || str.isEmpty()) ? false : true;
        if (str2 != null && !str2.isEmpty()) {
            z11 = true;
        }
        return z12 ? z11 ? new a(str, str2) : new b(str) : z11 ? new c(str2) : f39951a;
    }

    public abstract String c(String str);

    /* JADX INFO: compiled from: NameTransformer.java */
    protected static final class e extends s implements Serializable {
        protected e() {
        }

        @Override // ip.s
        public String c(String str) {
            return str;
        }
    }
}
