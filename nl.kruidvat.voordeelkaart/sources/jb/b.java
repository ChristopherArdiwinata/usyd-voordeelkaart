package jb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: ThreadExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljava/lang/Thread;", "", "errorMessage", "Lub/b;", "logger", "Lkotlin/Function0;", "Ll30/j0;", "onError", "a", "(Ljava/lang/Thread;Ljava/lang/String;Lub/b;Lz30/a;)V", "core_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void a(Thread thread, String str, ub.b logger, z30.a<j0> onError) {
        s.i(thread, "<this>");
        s.i(logger, "logger");
        s.i(onError, "onError");
        try {
            thread.start();
        } catch (IllegalThreadStateException e11) {
            if (str == null) {
                str = "";
            }
            logger.a("CashAppPay", str, e11);
            onError.invoke();
        } catch (InterruptedException e12) {
            if (str == null) {
                str = "";
            }
            logger.a("CashAppPay", str, e12);
            onError.invoke();
        }
    }

    public static /* synthetic */ void b(Thread thread, String str, ub.b bVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            aVar = a.f41683b;
        }
        a(thread, str, bVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: ThreadExtensions.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f41683b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }
}
