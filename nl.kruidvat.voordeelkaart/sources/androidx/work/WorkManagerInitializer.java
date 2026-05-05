package androidx.work;

import android.content.Context;
import androidx.work.a;
import java.util.Collections;
import java.util.List;
import ra.p0;
import ra.w;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements ja.a<p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8638a = w.i("WrkMgrInitializer");

    @Override // ja.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0 create(Context context) {
        w.e().a(f8638a, "Initializing WorkManager with default configuration.");
        p0.i(context, new a.C0123a().a());
        return p0.g(context);
    }

    @Override // ja.a
    public List<Class<? extends ja.a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}
