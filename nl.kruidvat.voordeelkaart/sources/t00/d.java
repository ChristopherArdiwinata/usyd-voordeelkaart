package t00;

import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f70312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f70313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f70314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, long j11, Continuation continuation) {
        super(2, continuation);
        this.f70313b = str;
        this.f70314c = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f70313b, this.f70314c, continuation);
        dVar.f70312a = obj;
        return dVar;
    }

    @Override // z30.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(j0.f45804a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        q30.b.f();
        v.b(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.f70312a;
        mutablePreferences.set(a.f70303c, this.f70313b);
        mutablePreferences.set(a.f70304d, kotlin.coroutines.jvm.internal.b.e(this.f70314c));
        return j0.f45804a;
    }
}
