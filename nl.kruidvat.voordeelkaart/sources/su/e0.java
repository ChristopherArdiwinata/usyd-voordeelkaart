package su;

/* JADX INFO: compiled from: DeliveryMechanism.java */
/* JADX INFO: loaded from: classes4.dex */
public enum e0 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f69479id;

    e0(int i11) {
        this.f69479id = i11;
    }

    public static e0 b(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    public int c() {
        return this.f69479id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f69479id);
    }
}
