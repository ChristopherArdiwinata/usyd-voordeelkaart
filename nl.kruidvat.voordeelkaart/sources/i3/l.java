package i3;

import com.adyen.threeds2.R;
import f3.TextContextMenuData;
import kotlin.Metadata;
import l30.j0;
import n5.i2;
import n5.j2;

/* JADX INFO: compiled from: TextContextMenuModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\b\u001a\u00020\u0004*\u00020\u00002\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u00012\u001e\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0001\u0012\u0004\u0012\u00020\u00040\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ln5/j;", "Lkotlin/Function1;", "Lf3/b;", "", "Ll30/j0;", "filterBlock", "Le3/a;", "builderBlock", "e", "(Ln5/j;Lz30/l;Lz30/l;)V", "Lf3/c;", "c", "(Ln5/j;)Lf3/c;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: TextContextMenuModifier.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.p implements z30.l<z30.l<? super f3.b, ? extends Boolean>, j0> {
        a(Object obj) {
            super(1, obj, e3.a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(z30.l<? super f3.b, ? extends Boolean> lVar) {
            m(lVar);
            return j0.f45804a;
        }

        public final void m(z30.l<? super f3.b, Boolean> lVar) {
            ((e3.a) this.receiver).b(lVar);
        }
    }

    public static final TextContextMenuData c(n5.j jVar) {
        final e3.a aVar = new e3.a();
        e(jVar, new a(aVar), new z30.l() { // from class: i3.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l.d(aVar, (z30.l) obj);
            }
        });
        return aVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(e3.a aVar, z30.l lVar) {
        lVar.invoke(aVar);
        return j0.f45804a;
    }

    private static final void e(n5.j jVar, final z30.l<? super z30.l<? super f3.b, Boolean>, j0> lVar, final z30.l<? super z30.l<? super e3.a, j0>, j0> lVar2) {
        j2.c(jVar, f.f36513a, new z30.l() { // from class: i3.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l.f(lVar2, lVar, (i2) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(z30.l lVar, z30.l lVar2, i2 i2Var) {
        if (i2Var instanceof i3.a) {
            lVar.invoke(((i3.a) i2Var).Z2());
            return true;
        }
        if (!(i2Var instanceof e)) {
            throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
        }
        lVar2.invoke(((e) i2Var).Z2());
        return true;
    }
}
