package w50;

import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k60.l2;
import k60.t0;
import k60.x0;
import k60.x1;
import p40.a1;
import p40.b;
import p40.b1;
import p40.e0;
import p40.h0;
import p40.h1;
import p40.n0;
import p40.t1;
import p40.u0;

/* JADX INFO: compiled from: DescriptorUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t50.c f83012a = new t50.c("kotlin.jvm.JvmName");

    public static boolean A(p40.m mVar) {
        return D(mVar, p40.f.ENUM_CLASS);
    }

    public static boolean B(p40.m mVar) {
        if (mVar == null) {
            a(36);
        }
        return D(mVar, p40.f.ENUM_ENTRY);
    }

    public static boolean C(p40.m mVar) {
        return D(mVar, p40.f.INTERFACE);
    }

    private static boolean D(p40.m mVar, p40.f fVar) {
        if (fVar == null) {
            a(37);
        }
        return (mVar instanceof p40.e) && ((p40.e) mVar).getKind() == fVar;
    }

    public static boolean E(p40.m mVar) {
        if (mVar == null) {
            a(1);
        }
        while (mVar != null) {
            if (u(mVar) || y(mVar)) {
                return true;
            }
            mVar = mVar.b();
        }
        return false;
    }

    private static boolean F(t0 t0Var, p40.m mVar) {
        if (t0Var == null) {
            a(30);
        }
        if (mVar == null) {
            a(31);
        }
        p40.h hVarH = t0Var.M0().h();
        if (hVarH == null) {
            return false;
        }
        p40.m mVarA = hVarH.J0();
        return (mVarA instanceof p40.h) && (mVar instanceof p40.h) && ((p40.h) mVar).j().equals(((p40.h) mVarA).j());
    }

    public static boolean G(p40.m mVar) {
        return (D(mVar, p40.f.CLASS) || D(mVar, p40.f.INTERFACE)) && ((p40.e) mVar).q() == e0.SEALED;
    }

    public static boolean H(p40.e eVar, p40.e eVar2) {
        if (eVar == null) {
            a(28);
        }
        if (eVar2 == null) {
            a(29);
        }
        return I(eVar.o(), eVar2.J0());
    }

    public static boolean I(t0 t0Var, p40.m mVar) {
        if (t0Var == null) {
            a(32);
        }
        if (mVar == null) {
            a(33);
        }
        if (F(t0Var, mVar)) {
            return true;
        }
        Iterator<t0> it = t0Var.M0().m().iterator();
        while (it.hasNext()) {
            if (I(it.next(), mVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(p40.m mVar) {
        return mVar != null && (mVar.b() instanceof n0);
    }

    public static boolean K(t1 t1Var, t0 t0Var) {
        if (t1Var == null) {
            a(65);
        }
        if (t0Var == null) {
            a(66);
        }
        if (t1Var.K() || x0.a(t0Var)) {
            return false;
        }
        if (l2.b(t0Var)) {
            return true;
        }
        m40.j jVarM = a60.e.m(t1Var);
        if (!m40.j.t0(t0Var)) {
            l60.e eVar = l60.e.f46344a;
            if (!eVar.b(jVarM.X(), t0Var) && !eVar.b(jVarM.L().o(), t0Var) && !eVar.b(jVarM.i(), t0Var) && !m40.t.d(t0Var)) {
                return false;
            }
        }
        return true;
    }

    public static <D extends p40.b> D L(D d11) {
        if (d11 == null) {
            a(58);
        }
        while (d11.getKind() == b.a.FAKE_OVERRIDE) {
            Collection<? extends p40.b> collectionD = d11.d();
            if (collectionD.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d11);
            }
            d11 = (D) collectionD.iterator().next();
        }
        return d11;
    }

    public static <D extends p40.q> D M(D d11) {
        if (d11 == null) {
            a(63);
        }
        if (d11 instanceof p40.b) {
            return L((p40.b) d11);
        }
        if (d11 == null) {
            a(64);
        }
        return d11;
    }

    private static /* synthetic */ void a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case 64:
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case 64:
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
            case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case 64:
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
            case 68:
            case R.styleable.AppCompatTheme_editTextColor /* 69 */:
            case 76:
            case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                objArr[0] = "innerClassName";
                break;
            case R.styleable.AppCompatTheme_colorError /* 56 */:
                objArr[0] = "location";
                break;
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                objArr[0] = "current";
                break;
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                objArr[0] = "result";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                objArr[0] = "memberDescriptor";
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
            case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                objArr[0] = "annotated";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
            case R.styleable.AppCompatTheme_panelBackground /* 86 */:
            case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
            case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                objArr[0] = "scope";
                break;
            case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
            case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
            case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                objArr[1] = "getSuperClassType";
                break;
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                objArr[1] = "unwrapFakeOverride";
                break;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                objArr[1] = "getContainingSourceFile";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                objArr[1] = "getAllDescriptors";
                break;
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                objArr[1] = "getFunctionByName";
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                objArr[1] = "getPropertyByName";
                break;
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i11) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case 64:
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
            case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
            case R.styleable.AppCompatTheme_colorError /* 56 */:
                objArr[2] = "getInnerClassByName";
                break;
            case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                objArr[2] = "isStaticNestedClass";
                break;
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                objArr[2] = "unwrapFakeOverride";
                break;
            case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
            case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                objArr[2] = "getJvmName";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                objArr[2] = "getContainingSourceFile";
                break;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                objArr[2] = "getAllDescriptors";
                break;
            case R.styleable.AppCompatTheme_panelBackground /* 86 */:
            case R.styleable.AppCompatTheme_panelMenuListTheme /* 87 */:
                objArr[2] = "getFunctionByName";
                break;
            case R.styleable.AppCompatTheme_popupMenuStyle /* 89 */:
            case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
            case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                objArr[2] = "getPropertyByName";
                break;
            case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 94 */:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
            case 49:
            case 50:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
            case 64:
            case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
            case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
            case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
            case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
            case R.styleable.AppCompatTheme_searchViewStyle /* 95 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(p40.m mVar, p40.m mVar2) {
        if (mVar == null) {
            a(16);
        }
        if (mVar2 == null) {
            a(17);
        }
        return g(mVar).equals(g(mVar2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <D extends p40.a> void c(D d11, Set<D> set) {
        if (d11 == null) {
            a(72);
        }
        if (set == 0) {
            a(73);
        }
        if (set.contains(d11)) {
            return;
        }
        Iterator<? extends p40.a> it = d11.J0().d().iterator();
        while (it.hasNext()) {
            p40.a aVarA = it.next().J0();
            c(aVarA, set);
            set.add(aVarA);
        }
    }

    public static <D extends p40.a> Set<D> d(D d11) {
        if (d11 == null) {
            a(70);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c(d11.J0(), linkedHashSet);
        return linkedHashSet;
    }

    public static p40.e e(t0 t0Var) {
        if (t0Var == null) {
            a(45);
        }
        return f(t0Var.M0());
    }

    public static p40.e f(x1 x1Var) {
        if (x1Var == null) {
            a(46);
        }
        p40.e eVar = (p40.e) x1Var.h();
        if (eVar == null) {
            a(47);
        }
        return eVar;
    }

    public static h0 g(p40.m mVar) {
        if (mVar == null) {
            a(21);
        }
        h0 h0VarI = i(mVar);
        if (h0VarI == null) {
            a(22);
        }
        return h0VarI;
    }

    public static h0 h(t0 t0Var) {
        if (t0Var == null) {
            a(20);
        }
        p40.h hVarH = t0Var.M0().h();
        if (hVarH == null) {
            return null;
        }
        return i(hVarH);
    }

    public static h0 i(p40.m mVar) {
        if (mVar == null) {
            a(23);
        }
        while (mVar != null) {
            if (mVar instanceof h0) {
                return (h0) mVar;
            }
            if (mVar instanceof u0) {
                return ((u0) mVar).A0();
            }
            mVar = mVar.b();
        }
        return null;
    }

    public static h1 j(p40.m mVar) {
        if (mVar == null) {
            a(81);
        }
        if (mVar instanceof a1) {
            mVar = ((a1) mVar).T();
        }
        if (mVar instanceof p40.p) {
            h1 h1VarB = ((p40.p) mVar).g().b();
            if (h1VarB == null) {
                a(82);
            }
            return h1VarB;
        }
        h1 h1Var = h1.f60916a;
        if (h1Var == null) {
            a(83);
        }
        return h1Var;
    }

    public static p40.u k(p40.e eVar, boolean z11) {
        if (eVar == null) {
            a(48);
        }
        p40.f kind = eVar.getKind();
        if (kind == p40.f.ENUM_CLASS || kind.b()) {
            p40.u uVar = p40.t.f60939a;
            if (uVar == null) {
                a(49);
            }
            return uVar;
        }
        if (G(eVar)) {
            if (z11) {
                p40.u uVar2 = p40.t.f60941c;
                if (uVar2 == null) {
                    a(50);
                }
                return uVar2;
            }
            p40.u uVar3 = p40.t.f60939a;
            if (uVar3 == null) {
                a(51);
            }
            return uVar3;
        }
        if (u(eVar)) {
            p40.u uVar4 = p40.t.f60950l;
            if (uVar4 == null) {
                a(52);
            }
            return uVar4;
        }
        p40.u uVar5 = p40.t.f60943e;
        if (uVar5 == null) {
            a(53);
        }
        return uVar5;
    }

    public static b1 l(p40.m mVar) {
        if (mVar == null) {
            a(0);
        }
        if (mVar instanceof p40.e) {
            return ((p40.e) mVar).I0();
        }
        return null;
    }

    public static t50.d m(p40.m mVar) {
        if (mVar == null) {
            a(2);
        }
        t50.c cVarO = o(mVar);
        return cVarO != null ? cVarO.i() : p(mVar);
    }

    public static t50.c n(p40.m mVar) {
        if (mVar == null) {
            a(3);
        }
        t50.c cVarO = o(mVar);
        if (cVarO == null) {
            cVarO = p(mVar).m();
        }
        if (cVarO == null) {
            a(4);
        }
        return cVarO;
    }

    private static t50.c o(p40.m mVar) {
        if (mVar == null) {
            a(5);
        }
        if ((mVar instanceof h0) || m60.l.m(mVar)) {
            return t50.c.f71093d;
        }
        if (mVar instanceof u0) {
            return ((u0) mVar).e();
        }
        if (mVar instanceof n0) {
            return ((n0) mVar).e();
        }
        return null;
    }

    private static t50.d p(p40.m mVar) {
        if (mVar == null) {
            a(6);
        }
        t50.d dVarB = m(mVar.b()).b(mVar.getName());
        if (dVarB == null) {
            a(7);
        }
        return dVarB;
    }

    public static <D extends p40.m> D q(p40.m mVar, Class<D> cls) {
        if (cls == null) {
            a(18);
        }
        return (D) r(mVar, cls, true);
    }

    public static <D extends p40.m> D r(p40.m mVar, Class<D> cls, boolean z11) {
        if (cls == null) {
            a(19);
        }
        if (mVar == null) {
            return null;
        }
        if (z11) {
            mVar = (D) mVar.b();
        }
        while (mVar != null) {
            if (cls.isInstance(mVar)) {
                return (D) mVar;
            }
            mVar = (D) mVar.b();
        }
        return null;
    }

    public static p40.e s(p40.e eVar) {
        if (eVar == null) {
            a(44);
        }
        Iterator<t0> it = eVar.j().m().iterator();
        while (it.hasNext()) {
            p40.e eVarE = e(it.next());
            if (eVarE.getKind() != p40.f.INTERFACE) {
                return eVarE;
            }
        }
        return null;
    }

    public static boolean t(p40.m mVar) {
        return D(mVar, p40.f.ANNOTATION_CLASS);
    }

    public static boolean u(p40.m mVar) {
        if (mVar == null) {
            a(34);
        }
        return v(mVar) && mVar.getName().equals(t50.h.f71110b);
    }

    public static boolean v(p40.m mVar) {
        return D(mVar, p40.f.CLASS);
    }

    public static boolean w(p40.m mVar) {
        return v(mVar) || A(mVar);
    }

    public static boolean x(p40.m mVar) {
        return D(mVar, p40.f.OBJECT) && ((p40.e) mVar).Y();
    }

    public static boolean y(p40.m mVar) {
        return (mVar instanceof p40.q) && ((p40.q) mVar).getVisibility() == p40.t.f60944f;
    }

    public static boolean z(p40.e eVar, p40.e eVar2) {
        if (eVar == null) {
            a(26);
        }
        if (eVar2 == null) {
            a(27);
        }
        Iterator<t0> it = eVar.j().m().iterator();
        while (it.hasNext()) {
            if (F(it.next(), eVar2.J0())) {
                return true;
            }
        }
        return false;
    }
}
