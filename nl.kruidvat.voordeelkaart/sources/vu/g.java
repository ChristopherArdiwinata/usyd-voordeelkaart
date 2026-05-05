package vu;

import androidx.annotation.NonNull;
import java.util.Arrays;
import vu.f0;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* JADX INFO: loaded from: classes4.dex */
final class g extends f0.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f81775b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    static final class b extends f0.d.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f81776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f81777b;

        b() {
        }

        @Override // vu.f0.d.b.a
        public f0.d.b a() {
            byte[] bArr;
            String str = this.f81776a;
            if (str != null && (bArr = this.f81777b) != null) {
                return new g(str, bArr);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f81776a == null) {
                sb2.append(" filename");
            }
            if (this.f81777b == null) {
                sb2.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // vu.f0.d.b.a
        public f0.d.b.a b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f81777b = bArr;
            return this;
        }

        @Override // vu.f0.d.b.a
        public f0.d.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f81776a = str;
            return this;
        }
    }

    @Override // vu.f0.d.b
    @NonNull
    public byte[] b() {
        return this.f81775b;
    }

    @Override // vu.f0.d.b
    @NonNull
    public String c() {
        return this.f81774a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.d.b) {
            f0.d.b bVar = (f0.d.b) obj;
            if (this.f81774a.equals(bVar.c())) {
                if (Arrays.equals(this.f81775b, bVar instanceof g ? ((g) bVar).f81775b : bVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f81774a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f81775b);
    }

    public String toString() {
        return "File{filename=" + this.f81774a + ", contents=" + Arrays.toString(this.f81775b) + "}";
    }

    private g(String str, byte[] bArr) {
        this.f81774a = str;
        this.f81775b = bArr;
    }
}
