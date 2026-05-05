package aj0;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Supplier f2377a;

    @Override // java.lang.ThreadLocal
    protected /* synthetic */ Object initialValue() {
        return this.f2377a.get();
    }
}
