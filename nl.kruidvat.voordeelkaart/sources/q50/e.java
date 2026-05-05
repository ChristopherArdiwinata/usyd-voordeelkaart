package q50;

import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.y;
import o50.p;
import o50.q;

/* JADX INFO: compiled from: NameResolverImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f62506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f62507b;

    /* JADX INFO: compiled from: NameResolverImpl.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62508a;

        static {
            int[] iArr = new int[p.c.EnumC0878c.values().length];
            try {
                iArr[p.c.EnumC0878c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.c.EnumC0878c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.c.EnumC0878c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62508a = iArr;
        }
    }

    public e(q strings, p qualifiedNames) {
        s.i(strings, "strings");
        s.i(qualifiedNames, "qualifiedNames");
        this.f62506a = strings;
        this.f62507b = qualifiedNames;
    }

    private final y<List<String>, List<String>, Boolean> c(int i11) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z11 = false;
        while (i11 != -1) {
            p.c cVarP = this.f62507b.p(i11);
            String strP = this.f62506a.p(cVarP.t());
            p.c.EnumC0878c enumC0878cR = cVarP.r();
            s.f(enumC0878cR);
            int i12 = a.f62508a[enumC0878cR.ordinal()];
            if (i12 == 1) {
                linkedList2.addFirst(strP);
            } else if (i12 == 2) {
                linkedList.addFirst(strP);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(strP);
                z11 = true;
            }
            i11 = cVarP.s();
        }
        return new y<>(linkedList, linkedList2, Boolean.valueOf(z11));
    }

    @Override // q50.d
    public boolean a(int i11) {
        return c(i11).f().booleanValue();
    }

    @Override // q50.d
    public String b(int i11) {
        y<List<String>, List<String>, Boolean> yVarC = c(i11);
        List<String> listA = yVarC.a();
        String strC0 = u.C0(yVarC.b(), ".", null, null, 0, null, null, 62, null);
        if (listA.isEmpty()) {
            return strC0;
        }
        return u.C0(listA, "/", null, null, 0, null, null, 62, null) + '/' + strC0;
    }

    @Override // q50.d
    public String getString(int i11) {
        String strP = this.f62506a.p(i11);
        s.h(strP, "getString(...)");
        return strP;
    }
}
