package eg0;

/* JADX INFO: loaded from: classes6.dex */
class m {

    private static class a implements cg0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f26544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final cg0.e f26546c;

        public a(int i11, String str, cg0.e eVar) {
            this.f26544a = i11;
            this.f26545b = str;
            this.f26546c = eVar;
        }

        @Override // cg0.d
        public String a() {
            return this.f26545b;
        }
    }

    private static class b implements cg0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f26547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f26548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f26549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final cg0.e f26550d;

        public b(int i11, int i12, String str, cg0.e eVar) {
            this.f26547a = i11;
            this.f26548b = i12;
            this.f26549c = str;
            this.f26550d = eVar;
        }

        @Override // cg0.d
        public String a() {
            return this.f26549c;
        }
    }

    static cg0.d a(cg0.j jVar, int i11, cg0.e eVar) {
        return new b(jVar.d() * 4, i11, jVar.c(), eVar);
    }

    static cg0.d b(cg0.j jVar, cg0.e eVar) {
        return new a(jVar.d() * 4, jVar.c(), eVar);
    }
}
