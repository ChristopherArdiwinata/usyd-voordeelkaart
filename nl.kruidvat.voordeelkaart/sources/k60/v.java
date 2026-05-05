package k60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p40.j1;

/* JADX INFO: compiled from: ClassTypeConstructorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class v extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p40.e f43268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<p40.l1> f43269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Collection<t0> f43270f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(p40.e eVar, List<? extends p40.l1> list, Collection<t0> collection, j60.n nVar) {
        super(nVar);
        if (eVar == null) {
            I(0);
        }
        if (list == null) {
            I(1);
        }
        if (collection == null) {
            I(2);
        }
        if (nVar == null) {
            I(3);
        }
        this.f43268d = eVar;
        this.f43269e = Collections.unmodifiableList(new ArrayList(list));
        this.f43270f = Collections.unmodifiableCollection(collection);
    }

    private static /* synthetic */ void I(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getParameters";
        } else if (i11 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i11 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i11 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // k60.w, k60.x1
    /* JADX INFO: renamed from: J */
    public p40.e h() {
        p40.e eVar = this.f43268d;
        if (eVar == null) {
            I(5);
        }
        return eVar;
    }

    @Override // k60.x1
    public List<p40.l1> getParameters() {
        List<p40.l1> list = this.f43269e;
        if (list == null) {
            I(4);
        }
        return list;
    }

    @Override // k60.x1
    public boolean i() {
        return true;
    }

    @Override // k60.q
    protected Collection<t0> r() {
        Collection<t0> collection = this.f43270f;
        if (collection == null) {
            I(6);
        }
        return collection;
    }

    public String toString() {
        return w50.i.m(this.f43268d).a();
    }

    @Override // k60.q
    protected p40.j1 w() {
        j1.a aVar = j1.a.f60920a;
        if (aVar == null) {
            I(7);
        }
        return aVar;
    }
}
