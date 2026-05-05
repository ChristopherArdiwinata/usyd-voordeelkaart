package u5;

import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ll30/i;", "", "T", "Lu5/a;", "parentValue", "childValue", "a", "(Lu5/a;Lu5/a;)Lu5/a;"}, k = 3, mv = {2, 0, 0})
public final class f0 extends kotlin.jvm.internal.u implements z30.p<AccessibilityAction<l30.i<? extends Boolean>>, AccessibilityAction<l30.i<? extends Boolean>>, AccessibilityAction<l30.i<? extends Boolean>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f75166b = new f0();

    public f0() {
        super(2);
    }

    @Override // z30.p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AccessibilityAction<l30.i<? extends Boolean>> invoke(AccessibilityAction<l30.i<? extends Boolean>> accessibilityAction, AccessibilityAction<l30.i<? extends Boolean>> accessibilityAction2) {
        String label;
        l30.i iVarA;
        if (accessibilityAction == null || (label = accessibilityAction.getLabel()) == null) {
            label = accessibilityAction2.getLabel();
        }
        if (accessibilityAction == null || (iVarA = accessibilityAction.a()) == null) {
            iVarA = accessibilityAction2.a();
        }
        return new AccessibilityAction<>(label, iVarA);
    }
}
