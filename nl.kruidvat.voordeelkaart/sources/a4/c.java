package a4;

import a4.d;
import a4.i;
import com.adyen.threeds2.R;
import kotlin.C3796b;
import kotlin.C3804c0;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3829f4;
import kotlin.Metadata;
import kotlin.SlotWriter;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: FixupList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J3\u0010\u0011\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u001a\u001a\u00020\u00072\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0003J;\u0010\"\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u001d\"\u0004\b\u0001\u0010\u001e2\u0006\u0010\u001f\u001a\u00028\u00002\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%¨\u0006("}, d2 = {"La4/c;", "La4/j;", "<init>", "()V", "", "e", "()Z", "Ll30/j0;", "a", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "d", "(Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "Lkotlin/Function0;", "", "factory", "", "insertIndex", "Lz3/b;", "groupAnchor", "b", "(Lz30/a;ILz3/b;)V", "c", "V", "T", "value", "Lkotlin/Function2;", "block", "f", "(Ljava/lang/Object;Lz30/p;)V", "La4/i;", "La4/i;", "operations", "pendingOperations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i operations = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i pendingOperations = new i();

    public final void a() {
        this.pendingOperations.a();
        this.operations.a();
    }

    public final void b(z30.a<? extends Object> factory, int insertIndex, C3796b groupAnchor) {
        i iVar = this.operations;
        d.o oVar = d.o.f623c;
        iVar.j(oVar);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), factory);
        iVarA.intArgs[iVarA.intArgsSize - iVarA.opCodes[iVarA.opCodesSize - 1].getInts()] = insertIndex;
        i.b.b(iVarA, d.t.a(1), groupAnchor);
        iVar.c(oVar);
        i iVar2 = this.pendingOperations;
        d.u uVar = d.u.f628c;
        iVar2.j(uVar);
        i iVarA2 = i.b.a(iVar2);
        iVarA2.intArgs[iVarA2.intArgsSize - iVarA2.opCodes[iVarA2.opCodesSize - 1].getInts()] = insertIndex;
        i.b.b(iVarA2, d.t.a(0), groupAnchor);
        iVar2.c(uVar);
    }

    public final void c() {
        if (!this.pendingOperations.g()) {
            C3804c0.c("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.pendingOperations.h(this.operations);
    }

    public final void d(InterfaceC3810d<?> applier, SlotWriter slots, InterfaceC3829f4 rememberManager, f errorContext) {
        if (!this.pendingOperations.f()) {
            C3804c0.c("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.operations.d(applier, slots, rememberManager, errorContext);
    }

    public final boolean e() {
        return this.operations.f();
    }

    public final <V, T> void f(V value, p<? super T, ? super V, j0> block) {
        i iVar = this.operations;
        d.h0 h0Var = d.h0.f613c;
        iVar.j(h0Var);
        i iVarA = i.b.a(iVar);
        i.b.b(iVarA, d.t.a(0), value);
        int iA = d.t.a(1);
        s.g(block, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        i.b.b(iVarA, iA, (p) u0.f(block, 2));
        iVar.c(h0Var);
    }
}
