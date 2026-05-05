package vs;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f81538a;

    /* synthetic */ j(i iVar) {
    }

    public final j a(Context context) {
        context.getClass();
        this.f81538a = context;
        return this;
    }

    @Override // vs.m
    public final l b() {
        at.n.a(this.f81538a, Context.class);
        return new l(this.f81538a, null);
    }
}
