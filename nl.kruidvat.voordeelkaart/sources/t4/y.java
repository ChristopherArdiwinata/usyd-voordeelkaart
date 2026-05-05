package t4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "Lkotlin/Function1;", "Lt4/v;", "Ll30/j0;", "scope", "a", "(Lo4/m;Lz30/l;)Lo4/m;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements c0, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ z30.l f71033a;

        a(z30.l lVar) {
            this.f71033a = lVar;
        }

        @Override // t4.c0
        public final /* synthetic */ void a(v vVar) {
            this.f71033a.invoke(vVar);
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return this.f71033a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof c0) && (obj instanceof kotlin.jvm.internal.m)) {
                return kotlin.jvm.internal.s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    public static final o4.m a(o4.m mVar, z30.l<? super v, l30.j0> lVar) {
        return mVar.x(new FocusPropertiesElement(new a(lVar)));
    }
}
