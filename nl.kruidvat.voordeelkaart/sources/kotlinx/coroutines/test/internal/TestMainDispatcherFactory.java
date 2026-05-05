package kotlinx.coroutines.test.internal;

import com.adyen.threeds2.R;
import f70.k0;
import f70.k2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k70.r;
import k70.t;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlinx.coroutines.test.internal.TestMainDispatcherFactory;
import l30.j0;
import l30.u;
import l30.v;
import q70.c;
import q70.f;
import z30.a;

/* JADX INFO: compiled from: TestMainDispatcherJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/test/internal/TestMainDispatcherFactory;", "Lk70/r;", "<init>", "()V", "", "allFactories", "Lf70/k2;", "b", "(Ljava/util/List;)Lf70/k2;", "", "c", "()I", "loadPriority", "kotlinx-coroutines-test"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TestMainDispatcherFactory implements r {
    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 f(r rVar, List list, TestMainDispatcherFactory testMainDispatcherFactory) {
        Object objB;
        try {
            k2 k2VarE = t.e(rVar, list);
            if (!t.c(k2VarE)) {
                return k2VarE;
            }
            try {
                u.Companion companion = u.INSTANCE;
                k2VarE.R1(k2VarE, new Runnable() { // from class: q70.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        TestMainDispatcherFactory.g();
                    }
                });
                objB = u.b(j0.f45804a);
            } catch (Throwable th2) {
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(v.a(th2));
            }
            f.b(u.e(objB));
            throw new KotlinNothingValueException();
        } catch (Throwable th3) {
            f.b(th3);
            throw new KotlinNothingValueException();
        }
    }

    @Override // k70.r
    public String a() {
        return r.a.a(this);
    }

    @Override // k70.r
    public k2 b(List<? extends r> allFactories) {
        Object obj;
        final ArrayList arrayList = new ArrayList();
        for (Object obj2 : allFactories) {
            if (((r) obj2) != this) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iC = ((r) next).c();
                do {
                    Object next2 = it.next();
                    int iC2 = ((r) next2).c();
                    if (iC < iC2) {
                        next = next2;
                        iC = iC2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        final r rVar = (r) obj;
        if (rVar == null) {
            rVar = k70.v.f43429a;
        }
        return new c(new a() { // from class: q70.d
            @Override // z30.a
            public final Object invoke() {
                return TestMainDispatcherFactory.f(rVar, arrayList, this);
            }
        });
    }

    @Override // k70.r
    public int c() {
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
    }
}
