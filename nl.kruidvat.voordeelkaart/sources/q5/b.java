package q5;

import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: AutofillIdCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f62462a;

    private b(AutofillId autofillId) {
        this.f62462a = autofillId;
    }

    public static b b(AutofillId autofillId) {
        return new b(autofillId);
    }

    public AutofillId a() {
        return a.a(this.f62462a);
    }
}
