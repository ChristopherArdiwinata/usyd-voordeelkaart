package kotlin;

import com.adyen.threeds2.R;
import jj0.a;
import jj0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import org.koin.core.error.KoinApplicationAlreadyStartedException;
import z30.l;

/* JADX INFO: renamed from: lj0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GlobalContext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u00042\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\fj\u0002`\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Llj0/b;", "Llj0/c;", "<init>", "()V", "Ljj0/b;", "koinApplication", "Ll30/j0;", "b", "(Ljj0/b;)V", "Ljj0/a;", "get", "()Ljj0/a;", "Lkotlin/Function1;", "Lorg/koin/dsl/KoinAppDeclaration;", "appDeclaration", "a", "(Lz30/l;)Ljj0/b;", "Ljj0/a;", "_koin", "c", "Ljj0/b;", "_koinApplication", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2470b implements InterfaceC2471c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2470b f48469a = new C2470b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static a _koin;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static b _koinApplication;

    private C2470b() {
    }

    private final void b(b koinApplication) throws KoinApplicationAlreadyStartedException {
        if (_koin != null) {
            throw new KoinApplicationAlreadyStartedException("A Koin Application has already been started");
        }
        _koinApplication = koinApplication;
        _koin = koinApplication.getKoin();
    }

    @Override // kotlin.InterfaceC2471c
    public b a(l<? super b, j0> appDeclaration) {
        b bVarA;
        s.i(appDeclaration, "appDeclaration");
        synchronized (this) {
            bVarA = b.INSTANCE.a();
            f48469a.b(bVarA);
            appDeclaration.invoke(bVarA);
            bVarA.a();
        }
        return bVarA;
    }

    @Override // kotlin.InterfaceC2471c
    public a get() {
        a aVar = _koin;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("KoinApplication has not been started");
    }
}
