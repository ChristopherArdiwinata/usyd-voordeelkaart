package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import f70.o0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import of.AddressInputModel;
import of.t;
import ol.d;
import ol.x;
import pl.AddressListItem;
import pl.AddressOutputData;
import z30.p;

/* JADX INFO: compiled from: AddressFormInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010\"J\u0019\u0010$\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b$\u0010\"J\u0019\u0010%\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b%\u0010\"J\u0019\u0010&\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b&\u0010\"J\u0019\u0010'\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b'\u0010\"J\u0019\u0010(\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b(\u0010\"J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\f*\u00020-2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00104\u001a\u00020\f2\u0006\u00103\u001a\u0002022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0002¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u000209¢\u0006\u0004\b>\u0010<R\u0016\u00106\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010N\u001a\u0004\u0018\u00010-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0016\u0010Q\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0016\u0010U\u001a\u0004\u0018\u00010R8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0016\u0010W\u001a\u0004\u0018\u00010R8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0016\u0010[\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0016\u0010]\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010ZR\u0016\u0010a\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010ZR\u0016\u0010c\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010ZR\u0016\u0010e\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010ZR\u0016\u0010i\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0016\u0010k\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010hR\u0016\u0010m\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010hR\u0016\u0010o\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010hR\u0016\u0010q\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010hR\u0016\u0010s\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010hR\u0016\u0010u\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010hR\u0016\u0010w\u001a\u0004\u0018\u00010f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010h¨\u0006x"}, d2 = {"Lcom/adyen/checkout/ui/core/internal/ui/view/AddressFormInput;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "T", "(Lf70/o0;)V", "", "Lpl/b;", "countryList", "V", "(Ljava/util/List;)V", "stateList", "X", "Lol/d;", "specification", "R", "(Lol/d;)V", "addressSpecification", "A", "B", "()V", "styleResId", "z", "(I)V", "O", "(Ljava/lang/Integer;)V", "C", "t", "G", "w", "J", "M", "Lpl/f;", "outputData", "W", "(Lpl/f;)V", "Landroid/widget/TextView;", "", "newText", m20.a.f49005b, "(Landroid/widget/TextView;Ljava/lang/String;)V", "Lol/a;", "delegate", "r", "(Lol/a;Lf70/o0;)V", "localizedContext", "F", "(Landroid/content/Context;)V", "", "isErrorFocusedPreviously", "s", "(Z)V", "isOptional", "U", "a", "Landroid/content/Context;", "b", "Lol/a;", "c", "Lol/d;", "currentSpec", "Lol/x;", "d", "Lol/x;", "countryAdapter", "e", "statesAdapter", "getTextViewHeader", "()Landroid/widget/TextView;", "textViewHeader", "getFormContainer", "()Landroid/widget/LinearLayout;", "formContainer", "Landroid/widget/AutoCompleteTextView;", "getAutoCompleteTextViewCountry", "()Landroid/widget/AutoCompleteTextView;", "autoCompleteTextViewCountry", "getAutoCompleteTextViewState", "autoCompleteTextViewState", "Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenTextInputEditText;", "getEditTextStreet", "()Lcom/adyen/checkout/ui/core/internal/ui/view/AdyenTextInputEditText;", "editTextStreet", "getEditTextHouseNumber", "editTextHouseNumber", "getEditTextApartmentSuite", "editTextApartmentSuite", "getEditTextPostalCode", "editTextPostalCode", "getEditTextCity", "editTextCity", "getEditTextProvinceTerritory", "editTextProvinceTerritory", "Lcom/google/android/material/textfield/TextInputLayout;", "getTextInputLayoutCountry", "()Lcom/google/android/material/textfield/TextInputLayout;", "textInputLayoutCountry", "getTextInputLayoutStreet", "textInputLayoutStreet", "getTextInputLayoutHouseNumber", "textInputLayoutHouseNumber", "getTextInputLayoutApartmentSuite", "textInputLayoutApartmentSuite", "getTextInputLayoutPostalCode", "textInputLayoutPostalCode", "getTextInputLayoutCity", "textInputLayoutCity", "getTextInputLayoutProvinceTerritory", "textInputLayoutProvinceTerritory", "getTextInputLayoutState", "textInputLayoutState", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AddressFormInput extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ol.a delegate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ol.d currentSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private x<AddressListItem> countryAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private x<AddressListItem> statesAdapter;

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AddressListItem f13862b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AddressListItem addressListItem) {
            super(1);
            this.f13862b = addressListItem;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.s("");
            updateAddressInputData.o(this.f13862b.getCode());
            updateAddressInputData.p(this.f13862b.getName());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13863a;

        static {
            int[] iArr = new int[ol.d.values().length];
            try {
                iArr[ol.d.BR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ol.d.CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ol.d.GB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ol.d.US.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ol.d.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13863a = iArr;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13864b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Editable editable) {
            super(1);
            this.f13864b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.m(this.f13864b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13865b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Editable editable) {
            super(1);
            this.f13865b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.n(this.f13865b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13866b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Editable editable) {
            super(1);
            this.f13866b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.q(this.f13866b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Editable editable) {
            super(1);
            this.f13867b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.r(this.f13867b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13868b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Editable editable) {
            super(1);
            this.f13868b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.s(this.f13868b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpl/b;", "it", "", "a", "(Lpl/b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class h extends u implements z30.l<AddressListItem, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f13869b = new h();

        h() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AddressListItem it) {
            s.i(it, "it");
            return Boolean.valueOf(it.getSelected());
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class i extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13871c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i11) {
            super(1);
            this.f13871c = i11;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.s(((AddressListItem) AddressFormInput.this.statesAdapter.getItem(this.f13871c)).getCode());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class j extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Editable f13872b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(Editable editable) {
            super(1);
            this.f13872b = editable;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.t(this.f13872b.toString());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput$subscribeCountryAndStateList$1", f = "AddressFormInput.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpl/f;", "addressOutputData", "Ll30/j0;", "<anonymous>", "(Lpl/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements p<AddressOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13874b;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AddressOutputData addressOutputData, Continuation<? super j0> continuation) {
            return ((k) create(addressOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            k kVar = AddressFormInput.this.new k(continuation);
            kVar.f13874b = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f13873a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            AddressOutputData addressOutputData = (AddressOutputData) this.f13874b;
            AddressFormInput.this.V(addressOutputData.e());
            AddressFormInput.this.X(addressOutputData.h());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpl/b;", "it", "", "a", "(Lpl/b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class l extends u implements z30.l<AddressListItem, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f13876b = new l();

        l() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AddressListItem it) {
            s.i(it, "it");
            return Boolean.valueOf(it.getSelected());
        }
    }

    /* JADX INFO: compiled from: AddressFormInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class m extends u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AddressListItem f13877b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(AddressListItem addressListItem) {
            super(1);
            this.f13877b = addressListItem;
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.s(this.f13877b.getCode());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddressFormInput(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void A(ol.d addressSpecification) {
        B();
        z(addressSpecification.getCountry().getStyleResId());
        d.AddressFieldSpec street = addressSpecification.getStreet();
        ol.a aVar = this.delegate;
        ol.a aVar2 = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        O(street.b(aVar.J().getIsOptional()));
        d.AddressFieldSpec houseNumber = addressSpecification.getHouseNumber();
        ol.a aVar3 = this.delegate;
        if (aVar3 == null) {
            s.y("delegate");
            aVar3 = null;
        }
        C(houseNumber.b(aVar3.J().getIsOptional()));
        d.AddressFieldSpec apartmentSuite = addressSpecification.getApartmentSuite();
        ol.a aVar4 = this.delegate;
        if (aVar4 == null) {
            s.y("delegate");
            aVar4 = null;
        }
        t(apartmentSuite.b(aVar4.J().getIsOptional()));
        d.AddressFieldSpec postalCode = addressSpecification.getPostalCode();
        ol.a aVar5 = this.delegate;
        if (aVar5 == null) {
            s.y("delegate");
            aVar5 = null;
        }
        G(postalCode.b(aVar5.J().getIsOptional()));
        d.AddressFieldSpec city = addressSpecification.getCity();
        ol.a aVar6 = this.delegate;
        if (aVar6 == null) {
            s.y("delegate");
            aVar6 = null;
        }
        w(city.b(aVar6.J().getIsOptional()));
        d.AddressFieldSpec stateProvince = addressSpecification.getStateProvince();
        ol.a aVar7 = this.delegate;
        if (aVar7 == null) {
            s.y("delegate");
            aVar7 = null;
        }
        J(stateProvince.b(aVar7.J().getIsOptional()));
        d.AddressFieldSpec stateProvince2 = addressSpecification.getStateProvince();
        ol.a aVar8 = this.delegate;
        if (aVar8 == null) {
            s.y("delegate");
        } else {
            aVar2 = aVar8;
        }
        M(stateProvince2.b(aVar2.J().getIsOptional()));
    }

    private final void B() {
        TextView textViewHeader = getTextViewHeader();
        if (textViewHeader != null) {
            int i11 = kl.i.f44858a;
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            rl.m.l(textViewHeader, i11, context, false, 4, null);
        }
    }

    private final void C(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutHouseNumber = getTextInputLayoutHouseNumber();
            if (textInputLayoutHouseNumber != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutHouseNumber, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextHouseNumber = getEditTextHouseNumber();
        if (editTextHouseNumber != null) {
            editTextHouseNumber.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.h
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.D(this.f63347a, editable);
                }
            });
            editTextHouseNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.i
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.E(this.f63348a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new e(it));
        TextInputLayout textInputLayoutHouseNumber = this$0.getTextInputLayoutHouseNumber();
        if (textInputLayoutHouseNumber != null) {
            rl.m.d(textInputLayoutHouseNumber);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutHouseNumber;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().f().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutHouseNumber2 = this$0.getTextInputLayoutHouseNumber();
            if (textInputLayoutHouseNumber2 != null) {
                rl.m.d(textInputLayoutHouseNumber2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutHouseNumber = this$0.getTextInputLayoutHouseNumber()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutHouseNumber, string);
    }

    private final void G(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutPostalCode = getTextInputLayoutPostalCode();
            if (textInputLayoutPostalCode != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutPostalCode, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextPostalCode = getEditTextPostalCode();
        if (editTextPostalCode != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                editTextPostalCode.setAutofillHints(new String[]{"postalCode"});
            }
            editTextPostalCode.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.m
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.H(this.f63352a, editable);
                }
            });
            editTextPostalCode.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.n
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.I(this.f63353a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new f(it));
        TextInputLayout textInputLayoutPostalCode = this$0.getTextInputLayoutPostalCode();
        if (textInputLayoutPostalCode != null) {
            rl.m.d(textInputLayoutPostalCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutPostalCode;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().g().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutPostalCode2 = this$0.getTextInputLayoutPostalCode();
            if (textInputLayoutPostalCode2 != null) {
                rl.m.d(textInputLayoutPostalCode2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutPostalCode = this$0.getTextInputLayoutPostalCode()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutPostalCode, string);
    }

    private final void J(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutProvinceTerritory = getTextInputLayoutProvinceTerritory();
            if (textInputLayoutProvinceTerritory != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutProvinceTerritory, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextProvinceTerritory = getEditTextProvinceTerritory();
        if (editTextProvinceTerritory != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                editTextProvinceTerritory.setAutofillHints(new String[]{"addressRegion"});
            }
            editTextProvinceTerritory.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.f
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.K(this.f63345a, editable);
                }
            });
            editTextProvinceTerritory.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.g
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.L(this.f63346a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new g(it));
        TextInputLayout textInputLayoutProvinceTerritory = this$0.getTextInputLayoutProvinceTerritory();
        if (textInputLayoutProvinceTerritory != null) {
            rl.m.d(textInputLayoutProvinceTerritory);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutProvinceTerritory;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().i().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutProvinceTerritory2 = this$0.getTextInputLayoutProvinceTerritory();
            if (textInputLayoutProvinceTerritory2 != null) {
                rl.m.d(textInputLayoutProvinceTerritory2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutProvinceTerritory = this$0.getTextInputLayoutProvinceTerritory()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutProvinceTerritory, string);
    }

    private final void M(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutState = getTextInputLayoutState();
            if (textInputLayoutState != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutState, iIntValue, context);
            }
        }
        AutoCompleteTextView autoCompleteTextViewState = getAutoCompleteTextViewState();
        if (autoCompleteTextViewState != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                autoCompleteTextViewState.setAutofillHints(new String[]{"addressRegion"});
            }
            AddressListItem addressListItem = (AddressListItem) this.statesAdapter.b(h.f13869b);
            autoCompleteTextViewState.setText(addressListItem != null ? addressListItem.getName() : null);
            autoCompleteTextViewState.setInputType(0);
            autoCompleteTextViewState.setAdapter(this.statesAdapter);
            autoCompleteTextViewState.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ql.l
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                    AddressFormInput.N(this.f63351a, adapterView, view, i11, j11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(AddressFormInput this$0, AdapterView adapterView, View view, int i11, long j11) {
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(this$0.new i(i11));
        TextInputLayout textInputLayoutState = this$0.getTextInputLayoutState();
        if (textInputLayoutState != null) {
            rl.m.d(textInputLayoutState);
        }
    }

    private final void O(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutStreet = getTextInputLayoutStreet();
            if (textInputLayoutStreet != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutStreet, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextStreet = getEditTextStreet();
        if (editTextStreet != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                editTextStreet.setAutofillHints(new String[]{"streetAddress"});
            }
            editTextStreet.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.d
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.P(this.f63343a, editable);
                }
            });
            editTextStreet.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.e
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.Q(this.f63344a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new j(it));
        TextInputLayout textInputLayoutStreet = this$0.getTextInputLayoutStreet();
        if (textInputLayoutStreet != null) {
            rl.m.d(textInputLayoutStreet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutStreet;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().j().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutStreet2 = this$0.getTextInputLayoutStreet();
            if (textInputLayoutStreet2 != null) {
                rl.m.d(textInputLayoutStreet2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutStreet = this$0.getTextInputLayoutStreet()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutStreet, string);
    }

    private final void R(ol.d specification) {
        int i11;
        int i12 = b.f13863a[specification.ordinal()];
        if (i12 == 1) {
            i11 = kl.g.f44829a;
        } else if (i12 == 2) {
            i11 = kl.g.f44830b;
        } else if (i12 == 3) {
            i11 = kl.g.f44832d;
        } else if (i12 == 4) {
            i11 = kl.g.f44834f;
        } else {
            if (i12 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = kl.g.f44831c;
        }
        boolean zHasFocus = hasFocus();
        LinearLayout formContainer = getFormContainer();
        if (formContainer != null) {
            formContainer.removeAllViews();
        }
        LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) getFormContainer(), true);
        ol.a aVar = this.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        W(aVar.J());
        A(specification);
        if (zHasFocus) {
            requestFocus();
        }
    }

    private final void S(TextView textView, String str) {
        if (s.e(str, textView.getText().toString())) {
            return;
        }
        textView.setText(str);
    }

    private final void T(o0 coroutineScope) {
        ol.a aVar = this.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        i70.i.K(i70.i.P(aVar.b0(), new k(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(List<AddressListItem> countryList) {
        Object next;
        ol.a aVar;
        AddressListItem addressListItem = (AddressListItem) this.countryAdapter.b(l.f13876b);
        this.countryAdapter.c(countryList);
        Iterator<T> it = countryList.iterator();
        while (true) {
            aVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((AddressListItem) next).getSelected()) {
                    break;
                }
            }
        }
        AddressListItem addressListItem2 = (AddressListItem) next;
        ol.d dVarA = ol.d.INSTANCE.a(addressListItem2 != null ? addressListItem2.getCode() : null);
        if (dVarA == this.currentSpec && s.e(addressListItem, addressListItem2)) {
            ol.a aVar2 = this.delegate;
            if (aVar2 == null) {
                s.y("delegate");
            } else {
                aVar = aVar2;
            }
            W(aVar.J());
            return;
        }
        this.currentSpec = dVarA;
        AutoCompleteTextView autoCompleteTextViewCountry = getAutoCompleteTextViewCountry();
        if (autoCompleteTextViewCountry != null) {
            autoCompleteTextViewCountry.setText(addressListItem2 != null ? addressListItem2.getName() : null);
        }
        R(dVarA);
    }

    private final void W(AddressOutputData outputData) {
        AdyenTextInputEditText editTextStreet = getEditTextStreet();
        if (editTextStreet != null) {
            S(editTextStreet, outputData.j().b());
        }
        AdyenTextInputEditText editTextHouseNumber = getEditTextHouseNumber();
        if (editTextHouseNumber != null) {
            S(editTextHouseNumber, outputData.f().b());
        }
        AdyenTextInputEditText editTextApartmentSuite = getEditTextApartmentSuite();
        if (editTextApartmentSuite != null) {
            S(editTextApartmentSuite, outputData.b().b());
        }
        AdyenTextInputEditText editTextPostalCode = getEditTextPostalCode();
        if (editTextPostalCode != null) {
            S(editTextPostalCode, outputData.g().b());
        }
        AdyenTextInputEditText editTextCity = getEditTextCity();
        if (editTextCity != null) {
            S(editTextCity, outputData.c().b());
        }
        AdyenTextInputEditText editTextProvinceTerritory = getEditTextProvinceTerritory();
        if (editTextProvinceTerritory != null) {
            S(editTextProvinceTerritory, outputData.i().b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(List<AddressListItem> stateList) {
        ol.a aVar;
        Object next;
        this.statesAdapter.c(stateList);
        Iterator<T> it = stateList.iterator();
        while (true) {
            aVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((AddressListItem) next).getSelected()) {
                    break;
                }
            }
        }
        AddressListItem addressListItem = (AddressListItem) next;
        if (addressListItem != null) {
            AutoCompleteTextView autoCompleteTextViewState = getAutoCompleteTextViewState();
            if (autoCompleteTextViewState != null) {
                autoCompleteTextViewState.setText(addressListItem.getName());
            }
            ol.a aVar2 = this.delegate;
            if (aVar2 == null) {
                s.y("delegate");
                aVar2 = null;
            }
            if (s.e(aVar2.J().i().b(), addressListItem.getCode())) {
                return;
            }
            ol.a aVar3 = this.delegate;
            if (aVar3 == null) {
                s.y("delegate");
            } else {
                aVar = aVar3;
            }
            aVar.y(new m(addressListItem));
        }
    }

    private final AutoCompleteTextView getAutoCompleteTextViewCountry() {
        return (AutoCompleteTextView) getRootView().findViewById(kl.f.f44804b);
    }

    private final AutoCompleteTextView getAutoCompleteTextViewState() {
        return (AutoCompleteTextView) getRootView().findViewById(kl.f.f44805c);
    }

    private final AdyenTextInputEditText getEditTextApartmentSuite() {
        return (AdyenTextInputEditText) getRootView().findViewById(kl.f.f44810h);
    }

    private final AdyenTextInputEditText getEditTextCity() {
        return (AdyenTextInputEditText) getRootView().findViewById(kl.f.f44811i);
    }

    private final AdyenTextInputEditText getEditTextHouseNumber() {
        return (AdyenTextInputEditText) getRootView().findViewById(kl.f.f44812j);
    }

    private final AdyenTextInputEditText getEditTextPostalCode() {
        LinearLayout formContainer = getFormContainer();
        if (formContainer != null) {
            return (AdyenTextInputEditText) formContainer.findViewById(kl.f.f44813k);
        }
        return null;
    }

    private final AdyenTextInputEditText getEditTextProvinceTerritory() {
        return (AdyenTextInputEditText) getRootView().findViewById(kl.f.f44814l);
    }

    private final AdyenTextInputEditText getEditTextStreet() {
        return (AdyenTextInputEditText) getRootView().findViewById(kl.f.f44815m);
    }

    private final LinearLayout getFormContainer() {
        return (LinearLayout) getRootView().findViewById(kl.f.f44820r);
    }

    private final TextInputLayout getTextInputLayoutApartmentSuite() {
        return (TextInputLayout) getRootView().findViewById(kl.f.f44826x);
    }

    private final TextInputLayout getTextInputLayoutCity() {
        return (TextInputLayout) getRootView().findViewById(kl.f.f44827y);
    }

    private final TextInputLayout getTextInputLayoutCountry() {
        return (TextInputLayout) getRootView().findViewById(kl.f.f44828z);
    }

    private final TextInputLayout getTextInputLayoutHouseNumber() {
        return (TextInputLayout) getRootView().findViewById(kl.f.A);
    }

    private final TextInputLayout getTextInputLayoutPostalCode() {
        LinearLayout formContainer = getFormContainer();
        if (formContainer != null) {
            return (TextInputLayout) formContainer.findViewById(kl.f.B);
        }
        return null;
    }

    private final TextInputLayout getTextInputLayoutProvinceTerritory() {
        return (TextInputLayout) getRootView().findViewById(kl.f.C);
    }

    private final TextInputLayout getTextInputLayoutState() {
        return (TextInputLayout) getRootView().findViewById(kl.f.D);
    }

    private final TextInputLayout getTextInputLayoutStreet() {
        return (TextInputLayout) getRootView().findViewById(kl.f.E);
    }

    private final TextView getTextViewHeader() {
        return (TextView) getRootView().findViewById(kl.f.K);
    }

    public static void i(AddressFormInput this$0, AdapterView adapterView, View view, int i11, long j11) {
        s.i(this$0, "this$0");
        AddressListItem addressListItem = (AddressListItem) this$0.countryAdapter.getItem(i11);
        ol.a aVar = this$0.delegate;
        ol.a aVar2 = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        if (!s.e(aVar.J().d().b(), addressListItem.getCode())) {
            ol.a aVar3 = this$0.delegate;
            if (aVar3 == null) {
                s.y("delegate");
            } else {
                aVar2 = aVar3;
            }
            aVar2.y(new a(addressListItem));
            this$0.R(ol.d.INSTANCE.a(addressListItem.getCode()));
        }
        TextInputLayout textInputLayoutCountry = this$0.getTextInputLayoutCountry();
        if (textInputLayoutCountry != null) {
            rl.m.d(textInputLayoutCountry);
        }
    }

    private final void t(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutApartmentSuite = getTextInputLayoutApartmentSuite();
            if (textInputLayoutApartmentSuite != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutApartmentSuite, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextApartmentSuite = getEditTextApartmentSuite();
        if (editTextApartmentSuite != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                editTextApartmentSuite.setAutofillHints(new String[]{"aptNumber"});
            }
            editTextApartmentSuite.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.j
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.u(this.f63349a, editable);
                }
            });
            editTextApartmentSuite.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.k
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.v(this.f63350a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new c(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutApartmentSuite;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().b().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutApartmentSuite2 = this$0.getTextInputLayoutApartmentSuite();
            if (textInputLayoutApartmentSuite2 != null) {
                rl.m.d(textInputLayoutApartmentSuite2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutApartmentSuite = this$0.getTextInputLayoutApartmentSuite()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutApartmentSuite, string);
    }

    private final void w(Integer styleResId) {
        if (styleResId != null) {
            int iIntValue = styleResId.intValue();
            TextInputLayout textInputLayoutCity = getTextInputLayoutCity();
            if (textInputLayoutCity != null) {
                Context context = this.localizedContext;
                if (context == null) {
                    s.y("localizedContext");
                    context = null;
                }
                rl.m.i(textInputLayoutCity, iIntValue, context);
            }
        }
        AdyenTextInputEditText editTextCity = getEditTextCity();
        if (editTextCity != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                editTextCity.setAutofillHints(new String[]{"addressLocality"});
            }
            editTextCity.setOnChangeListener(new AdyenTextInputEditText.b() { // from class: ql.b
                @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText.b
                public final void a(Editable editable) {
                    AddressFormInput.x(this.f63341a, editable);
                }
            });
            editTextCity.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ql.c
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    AddressFormInput.y(this.f63342a, view, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(AddressFormInput this$0, Editable it) {
        s.i(this$0, "this$0");
        s.i(it, "it");
        ol.a aVar = this$0.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        aVar.y(new d(it));
        TextInputLayout textInputLayoutCity = this$0.getTextInputLayoutCity();
        if (textInputLayoutCity != null) {
            rl.m.d(textInputLayoutCity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(AddressFormInput this$0, View view, boolean z11) {
        TextInputLayout textInputLayoutCity;
        s.i(this$0, "this$0");
        ol.a aVar = this$0.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().c().getValidation();
        if (z11) {
            TextInputLayout textInputLayoutCity2 = this$0.getTextInputLayoutCity();
            if (textInputLayoutCity2 != null) {
                rl.m.d(textInputLayoutCity2);
                return;
            }
            return;
        }
        if (!(validation instanceof t.Invalid) || (textInputLayoutCity = this$0.getTextInputLayoutCity()) == null) {
            return;
        }
        Context context2 = this$0.localizedContext;
        if (context2 == null) {
            s.y("localizedContext");
        } else {
            context = context2;
        }
        String string = context.getString(((t.Invalid) validation).getReason());
        s.h(string, "getString(...)");
        rl.m.m(textInputLayoutCity, string);
    }

    private final void z(int styleResId) {
        Object next;
        TextInputLayout textInputLayoutCountry = getTextInputLayoutCountry();
        if (textInputLayoutCountry != null) {
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            rl.m.i(textInputLayoutCountry, styleResId, context);
        }
        ol.a aVar = this.delegate;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        Iterator<T> it = aVar.J().e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((AddressListItem) next).getSelected()) {
                    break;
                }
            }
        }
        AddressListItem addressListItem = (AddressListItem) next;
        String name = addressListItem != null ? addressListItem.getName() : null;
        AutoCompleteTextView autoCompleteTextViewCountry = getAutoCompleteTextViewCountry();
        if (autoCompleteTextViewCountry != null) {
            autoCompleteTextViewCountry.setText(name);
        }
    }

    public final void F(Context localizedContext) {
        s.i(localizedContext, "localizedContext");
        this.localizedContext = localizedContext;
    }

    public final void U(boolean isOptional) {
        d.Companion companion = ol.d.INSTANCE;
        ol.a aVar = this.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        ol.d dVarA = companion.a(aVar.J().d().b());
        Integer numB = dVarA.getStreet().b(isOptional);
        if (numB != null) {
            int iIntValue = numB.intValue();
            TextInputLayout textInputLayoutStreet = getTextInputLayoutStreet();
            if (textInputLayoutStreet != null) {
                Context context2 = this.localizedContext;
                if (context2 == null) {
                    s.y("localizedContext");
                    context2 = null;
                }
                rl.m.i(textInputLayoutStreet, iIntValue, context2);
            }
        }
        Integer numB2 = dVarA.getHouseNumber().b(isOptional);
        if (numB2 != null) {
            int iIntValue2 = numB2.intValue();
            TextInputLayout textInputLayoutHouseNumber = getTextInputLayoutHouseNumber();
            if (textInputLayoutHouseNumber != null) {
                Context context3 = this.localizedContext;
                if (context3 == null) {
                    s.y("localizedContext");
                    context3 = null;
                }
                rl.m.i(textInputLayoutHouseNumber, iIntValue2, context3);
            }
        }
        Integer numB3 = dVarA.getApartmentSuite().b(isOptional);
        if (numB3 != null) {
            int iIntValue3 = numB3.intValue();
            TextInputLayout textInputLayoutApartmentSuite = getTextInputLayoutApartmentSuite();
            if (textInputLayoutApartmentSuite != null) {
                Context context4 = this.localizedContext;
                if (context4 == null) {
                    s.y("localizedContext");
                    context4 = null;
                }
                rl.m.i(textInputLayoutApartmentSuite, iIntValue3, context4);
            }
        }
        Integer numB4 = dVarA.getPostalCode().b(isOptional);
        if (numB4 != null) {
            int iIntValue4 = numB4.intValue();
            TextInputLayout textInputLayoutPostalCode = getTextInputLayoutPostalCode();
            if (textInputLayoutPostalCode != null) {
                Context context5 = this.localizedContext;
                if (context5 == null) {
                    s.y("localizedContext");
                    context5 = null;
                }
                rl.m.i(textInputLayoutPostalCode, iIntValue4, context5);
            }
        }
        Integer numB5 = dVarA.getCity().b(isOptional);
        if (numB5 != null) {
            int iIntValue5 = numB5.intValue();
            TextInputLayout textInputLayoutCity = getTextInputLayoutCity();
            if (textInputLayoutCity != null) {
                Context context6 = this.localizedContext;
                if (context6 == null) {
                    s.y("localizedContext");
                    context6 = null;
                }
                rl.m.i(textInputLayoutCity, iIntValue5, context6);
            }
        }
        Integer numB6 = dVarA.getStateProvince().b(isOptional);
        if (numB6 != null) {
            int iIntValue6 = numB6.intValue();
            TextInputLayout textInputLayoutProvinceTerritory = getTextInputLayoutProvinceTerritory();
            if (textInputLayoutProvinceTerritory != null) {
                Context context7 = this.localizedContext;
                if (context7 == null) {
                    s.y("localizedContext");
                    context7 = null;
                }
                rl.m.i(textInputLayoutProvinceTerritory, iIntValue6, context7);
            }
        }
        Integer numB7 = dVarA.getStateProvince().b(isOptional);
        if (numB7 != null) {
            int iIntValue7 = numB7.intValue();
            TextInputLayout textInputLayoutState = getTextInputLayoutState();
            if (textInputLayoutState != null) {
                Context context8 = this.localizedContext;
                if (context8 == null) {
                    s.y("localizedContext");
                } else {
                    context = context8;
                }
                rl.m.i(textInputLayoutState, iIntValue7, context);
            }
        }
    }

    public final void r(ol.a delegate, o0 coroutineScope) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        this.delegate = delegate;
        T(coroutineScope);
    }

    public final void s(boolean isErrorFocusedPreviously) {
        ol.a aVar = this.delegate;
        Context context = null;
        if (aVar == null) {
            s.y("delegate");
            aVar = null;
        }
        t validation = aVar.J().d().getValidation();
        boolean z11 = true;
        if (validation instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutCountry = getTextInputLayoutCountry();
                if (textInputLayoutCountry != null) {
                    textInputLayoutCountry.requestFocus();
                }
                isErrorFocusedPreviously = true;
            }
            TextInputLayout textInputLayoutCountry2 = getTextInputLayoutCountry();
            if (textInputLayoutCountry2 != null) {
                Context context2 = this.localizedContext;
                if (context2 == null) {
                    s.y("localizedContext");
                    context2 = null;
                }
                String string = context2.getString(((t.Invalid) validation).getReason());
                s.h(string, "getString(...)");
                rl.m.m(textInputLayoutCountry2, string);
            }
        }
        ol.a aVar2 = this.delegate;
        if (aVar2 == null) {
            s.y("delegate");
            aVar2 = null;
        }
        t validation2 = aVar2.J().j().getValidation();
        if (validation2 instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutStreet = getTextInputLayoutStreet();
                if (textInputLayoutStreet != null) {
                    textInputLayoutStreet.requestFocus();
                }
                isErrorFocusedPreviously = true;
            }
            TextInputLayout textInputLayoutStreet2 = getTextInputLayoutStreet();
            if (textInputLayoutStreet2 != null) {
                Context context3 = this.localizedContext;
                if (context3 == null) {
                    s.y("localizedContext");
                    context3 = null;
                }
                String string2 = context3.getString(((t.Invalid) validation2).getReason());
                s.h(string2, "getString(...)");
                rl.m.m(textInputLayoutStreet2, string2);
            }
        }
        ol.a aVar3 = this.delegate;
        if (aVar3 == null) {
            s.y("delegate");
            aVar3 = null;
        }
        t validation3 = aVar3.J().f().getValidation();
        if (validation3 instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutHouseNumber = getTextInputLayoutHouseNumber();
                if (textInputLayoutHouseNumber != null) {
                    textInputLayoutHouseNumber.requestFocus();
                }
                isErrorFocusedPreviously = true;
            }
            TextInputLayout textInputLayoutHouseNumber2 = getTextInputLayoutHouseNumber();
            if (textInputLayoutHouseNumber2 != null) {
                Context context4 = this.localizedContext;
                if (context4 == null) {
                    s.y("localizedContext");
                    context4 = null;
                }
                String string3 = context4.getString(((t.Invalid) validation3).getReason());
                s.h(string3, "getString(...)");
                rl.m.m(textInputLayoutHouseNumber2, string3);
            }
        }
        ol.a aVar4 = this.delegate;
        if (aVar4 == null) {
            s.y("delegate");
            aVar4 = null;
        }
        t validation4 = aVar4.J().b().getValidation();
        if (validation4 instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutApartmentSuite = getTextInputLayoutApartmentSuite();
                if (textInputLayoutApartmentSuite != null) {
                    textInputLayoutApartmentSuite.requestFocus();
                }
                isErrorFocusedPreviously = true;
            }
            TextInputLayout textInputLayoutApartmentSuite2 = getTextInputLayoutApartmentSuite();
            if (textInputLayoutApartmentSuite2 != null) {
                Context context5 = this.localizedContext;
                if (context5 == null) {
                    s.y("localizedContext");
                    context5 = null;
                }
                String string4 = context5.getString(((t.Invalid) validation4).getReason());
                s.h(string4, "getString(...)");
                rl.m.m(textInputLayoutApartmentSuite2, string4);
            }
        }
        ol.a aVar5 = this.delegate;
        if (aVar5 == null) {
            s.y("delegate");
            aVar5 = null;
        }
        t validation5 = aVar5.J().g().getValidation();
        if (validation5 instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutPostalCode = getTextInputLayoutPostalCode();
                if (textInputLayoutPostalCode != null) {
                    textInputLayoutPostalCode.requestFocus();
                }
                isErrorFocusedPreviously = true;
            }
            TextInputLayout textInputLayoutPostalCode2 = getTextInputLayoutPostalCode();
            if (textInputLayoutPostalCode2 != null) {
                Context context6 = this.localizedContext;
                if (context6 == null) {
                    s.y("localizedContext");
                    context6 = null;
                }
                String string5 = context6.getString(((t.Invalid) validation5).getReason());
                s.h(string5, "getString(...)");
                rl.m.m(textInputLayoutPostalCode2, string5);
            }
        }
        ol.a aVar6 = this.delegate;
        if (aVar6 == null) {
            s.y("delegate");
            aVar6 = null;
        }
        t validation6 = aVar6.J().c().getValidation();
        if (validation6 instanceof t.Invalid) {
            if (isErrorFocusedPreviously) {
                z11 = isErrorFocusedPreviously;
            } else {
                TextInputLayout textInputLayoutCity = getTextInputLayoutCity();
                if (textInputLayoutCity != null) {
                    textInputLayoutCity.requestFocus();
                }
            }
            TextInputLayout textInputLayoutCity2 = getTextInputLayoutCity();
            if (textInputLayoutCity2 != null) {
                Context context7 = this.localizedContext;
                if (context7 == null) {
                    s.y("localizedContext");
                    context7 = null;
                }
                String string6 = context7.getString(((t.Invalid) validation6).getReason());
                s.h(string6, "getString(...)");
                rl.m.m(textInputLayoutCity2, string6);
            }
            isErrorFocusedPreviously = z11;
        }
        ol.a aVar7 = this.delegate;
        if (aVar7 == null) {
            s.y("delegate");
            aVar7 = null;
        }
        t validation7 = aVar7.J().i().getValidation();
        if (validation7 instanceof t.Invalid) {
            if (!isErrorFocusedPreviously) {
                TextInputLayout textInputLayoutProvinceTerritory = getTextInputLayoutProvinceTerritory();
                if (textInputLayoutProvinceTerritory != null) {
                    textInputLayoutProvinceTerritory.requestFocus();
                }
                TextInputLayout textInputLayoutState = getTextInputLayoutState();
                if (textInputLayoutState != null) {
                    textInputLayoutState.requestFocus();
                }
            }
            TextInputLayout textInputLayoutProvinceTerritory2 = getTextInputLayoutProvinceTerritory();
            if (textInputLayoutProvinceTerritory2 != null) {
                Context context8 = this.localizedContext;
                if (context8 == null) {
                    s.y("localizedContext");
                    context8 = null;
                }
                String string7 = context8.getString(((t.Invalid) validation7).getReason());
                s.h(string7, "getString(...)");
                rl.m.m(textInputLayoutProvinceTerritory2, string7);
            }
            TextInputLayout textInputLayoutState2 = getTextInputLayoutState();
            if (textInputLayoutState2 != null) {
                Context context9 = this.localizedContext;
                if (context9 == null) {
                    s.y("localizedContext");
                } else {
                    context = context9;
                }
                String string8 = context.getString(((t.Invalid) validation7).getReason());
                s.h(string8, "getString(...)");
                rl.m.m(textInputLayoutState2, string8);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddressFormInput(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ AddressFormInput(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFormInput(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        this.countryAdapter = new x<>(context);
        this.statesAdapter = new x<>(context);
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(kl.g.f44833e, (ViewGroup) this, true);
        AutoCompleteTextView autoCompleteTextViewCountry = getAutoCompleteTextViewCountry();
        if (autoCompleteTextViewCountry != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                autoCompleteTextViewCountry.setAutofillHints(new String[]{"addressCountry"});
            }
            autoCompleteTextViewCountry.setInputType(0);
            autoCompleteTextViewCountry.setAdapter(this.countryAdapter);
            autoCompleteTextViewCountry.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ql.a
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i12, long j11) {
                    AddressFormInput.i(this.f63340a, adapterView, view, i12, j11);
                }
            });
        }
    }
}
