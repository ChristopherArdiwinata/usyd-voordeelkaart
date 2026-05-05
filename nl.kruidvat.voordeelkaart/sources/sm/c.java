package sm;

/* JADX INFO: compiled from: FileExtension.java */
/* JADX INFO: loaded from: classes3.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");

    public final String extension;

    c(String str) {
        this.extension = str;
    }

    public String b() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}
