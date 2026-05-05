package bk0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;
import l30.q;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: KoinJavaComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lbk0/b;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "clazz", "Luj0/a;", "qualifier", "Lkotlin/Function0;", "Ltj0/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Ll30/m;", "d", "(Ljava/lang/Class;Luj0/a;Lz30/a;)Ll30/m;", "b", "(Ljava/lang/Class;Luj0/a;Lz30/a;)Ljava/lang/Object;", "Ljj0/a;", "c", "()Ljj0/a;", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10564a = new b();

    private b() {
    }

    public static final <T> T b(Class<?> clazz, uj0.a qualifier, z30.a<? extends DefinitionParameters> parameters) {
        s.i(clazz, "clazz");
        return (T) c().d(y30.a.e(clazz), qualifier, parameters);
    }

    public static final jj0.a c() {
        return ck0.b.f13105a.a().get();
    }

    public static final <T> m<T> d(final Class<?> clazz, final uj0.a qualifier, final z30.a<? extends DefinitionParameters> parameters) {
        s.i(clazz, "clazz");
        return n.a(q.SYNCHRONIZED, new z30.a() { // from class: bk0.a
            @Override // z30.a
            public final Object invoke() {
                return b.f(clazz, qualifier, parameters);
            }
        });
    }

    public static /* synthetic */ m e(Class cls, uj0.a aVar, z30.a aVar2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        if ((i11 & 4) != 0) {
            aVar2 = null;
        }
        return d(cls, aVar, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(Class cls, uj0.a aVar, z30.a aVar2) {
        return b(cls, aVar, aVar2);
    }
}
