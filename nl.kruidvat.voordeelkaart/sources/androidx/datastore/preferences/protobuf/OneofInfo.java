package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
@CheckReturnValue
final class OneofInfo {
    private final java.lang.reflect.Field caseField;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f6810id;
    private final java.lang.reflect.Field valueField;

    public OneofInfo(int i11, java.lang.reflect.Field field, java.lang.reflect.Field field2) {
        this.f6810id = i11;
        this.caseField = field;
        this.valueField = field2;
    }

    public java.lang.reflect.Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f6810id;
    }

    public java.lang.reflect.Field getValueField() {
        return this.valueField;
    }
}
