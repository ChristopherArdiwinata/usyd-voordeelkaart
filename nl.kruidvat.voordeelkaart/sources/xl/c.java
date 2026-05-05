package xl;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import sf.b;
import wl.b;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: UPIIntentGenericAppViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lxl/c;", "Lxl/d;", "Ltl/b;", "binding", "<init>", "(Ltl/b;)V", "", "isChecked", "Ll30/j0;", "R", "(Z)V", "Lwl/b;", "item", "Lkotlin/Function1;", "onClickListener", "O", "(Lwl/b;Lz30/l;)V", "u", "Ltl/b;", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends d {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final tl.b binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(tl.b binding) {
        super(binding);
        s.i(binding, "binding");
        this.binding = binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(l onClickListener, wl.b item, View view) {
        s.i(onClickListener, "$onClickListener");
        s.i(item, "$item");
        onClickListener.invoke(item);
    }

    private final void R(boolean isChecked) {
        this.binding.f73882f.setChecked(isChecked);
    }

    @Override // xl.d
    public void O(final wl.b item, final l<? super wl.b, j0> onClickListener) {
        s.i(item, "item");
        s.i(onClickListener, "onClickListener");
        if ((item instanceof b.GenericApp ? (b.GenericApp) item : null) != null) {
            this.f8100a.setOnClickListener(new View.OnClickListener() { // from class: xl.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.Q(onClickListener, item, view);
                }
            });
            R(item.getIsSelected());
            return;
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = c.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Item type is not recognized, thus the item can not be bound", null);
        }
    }
}
