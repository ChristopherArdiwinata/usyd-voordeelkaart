package atd.av;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import atd.y.getAdditionalDetails;
import com.adyen.threeds2.R;

/* JADX INFO: loaded from: classes3.dex */
public final class AuthenticationRequestParameters extends LinearLayout implements View.OnClickListener {
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private final Button AuthenticationRequestParameters;
    private getSDKReferenceNumber getSDKReferenceNumber;
    private final TextView getSDKTransactionID;

    public interface getSDKReferenceNumber {
        void getSDKAppID();
    }

    public AuthenticationRequestParameters(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = getDeviceData;
        int i12 = (((i11 ^ 102) + ((i11 & 102) << 1)) - 1) % 128;
        getSDKAppID = i12;
        if (this.getSDKReferenceNumber != null) {
            getDeviceData = (i12 + 67) % 128;
            if (view.equals(this.AuthenticationRequestParameters)) {
                int sDKAppID = getAdditionalDetails.AuthenticationRequestParameters.getSDKAppID();
                int i13 = ~sDKAppID;
                int i14 = ~sDKAppID;
                int i15 = (i14 | sDKAppID) & i13;
                int i16 = (i15 & (-1376187192)) | ((-1376187192) ^ i15);
                int i17 = (i16 | (~i16)) & (~i16);
                int i18 = (i17 & 302264598) | (302264598 ^ i17);
                int i19 = (-543755401) & sDKAppID;
                int i21 = ~(((-543755401) ^ sDKAppID) | i19);
                int i22 = (-967631016) - (~(-(~(-(-(((i18 & i21) | (i18 ^ i21)) * (-252)))))));
                int i23 = ((i22 ^ (-1)) + (i22 << 1)) - 412592420;
                int i24 = (-1376187192) & i13;
                int i25 = ((i13 | (-1376187192)) & (~i24)) | i24;
                int i26 = (1617677993 & i25) | ((~i25) & (-1617677994));
                int i27 = i25 & (-1617677994);
                int i28 = (i27 & i26) | (i26 ^ i27);
                int i29 = (i28 | (~i28)) & (~i28);
                int i31 = (sDKAppID & 543755400) | (i14 & (-543755401));
                int i32 = ~((i31 & i19) | (i31 ^ i19));
                int i33 = i29 & i32;
                int i34 = (i32 | i29) & (~i33);
                int i35 = -(-(((i34 & i33) | (i34 ^ i33)) * 252));
                int i36 = i23 ^ i35;
                int i37 = -(-((i35 & i23) << 1));
                int i38 = (i36 & i37) + (i37 | i36);
                int sDKAppID2 = getAdditionalDetails.AuthenticationRequestParameters.getSDKAppID();
                int i39 = ~sDKAppID2;
                int i41 = ((-948063644) & i39) | (sDKAppID2 & 948063643);
                int i42 = (-948063644) & sDKAppID2;
                int i43 = (i41 & i42) | (i41 ^ i42);
                int i44 = (i43 | (~i43)) & (~i43);
                int i45 = ((~i44) & 8407448) | ((-8407449) & i44);
                int i46 = i44 & 8407448;
                int i47 = ((i46 & i45) | (i45 ^ i46)) * (-280);
                int i48 = (-1233908078) | i47;
                int i49 = (i48 << 1) - ((~(i47 & (-1233908078))) & i48);
                int i51 = (-948063644) & sDKAppID2;
                int i52 = (~i51) & ((-948063644) | sDKAppID2);
                int i53 = ~((i51 & i52) | (i52 ^ i51));
                int i54 = (79985656 ^ sDKAppID2) | (79985656 & sDKAppID2);
                int i55 = (i54 | (~i54)) & (~i54);
                int i56 = (i49 - (~(-(-(((i53 & i55) | (i53 ^ i55)) * 140))))) - 1;
                int i57 = ((-939656196) & i39) | (939656195 & sDKAppID2);
                int i58 = (-939656196) & sDKAppID2;
                int i59 = ~((i58 & i57) | (i57 ^ i58));
                int i61 = ~sDKAppID2;
                int i62 = (sDKAppID2 | i39) & i61;
                int i63 = (i62 & (-948063644)) | ((~i62) & (-948063644)) | (i62 & 948063643);
                int i64 = ~((i63 & (-79985657)) | (i63 & 79985656) | ((~i63) & (-79985657)));
                int i65 = i59 & i64;
                int i66 = (i64 | i59) & (~i65);
                int i67 = (i66 & i65) | (i66 ^ i65);
                int i68 = 79985656 & i61;
                int i69 = i68 | ((~i68) & (79985656 | i61));
                int i71 = i69 & 948063643;
                int i72 = ~(((i69 | 948063643) & (~i71)) | i71);
                int i73 = i67 & i72;
                int i74 = (i67 | i72) & (~i73);
                int i75 = -(-(((i74 & i73) | (i74 ^ i73)) * 140));
                if (i38 > (i56 & i75) + (i75 | i56)) {
                    this.getSDKReferenceNumber.getSDKAppID();
                    int i76 = 69 / 0;
                } else {
                    this.getSDKReferenceNumber.getSDKAppID();
                }
            }
        }
        int i77 = getDeviceData;
        int i78 = (i77 & (-96)) | ((~i77) & 95);
        int i79 = -(-((i77 & 95) << 1));
        getSDKAppID = (((i78 | i79) << 1) - (i79 ^ i78)) % 128;
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i11) {
        int i12 = getDeviceData;
        int i13 = i12 & 45;
        getSDKAppID = (i13 + ((i12 ^ 45) | i13)) % 128;
        getChildAt(0).setBackgroundColor(i11);
        int i14 = getSDKAppID;
        int i15 = (i14 ^ 95) + ((i14 & 95) << 1);
        getDeviceData = i15 % 128;
        if (i15 % 2 != 0) {
            throw null;
        }
    }

    public final void setCancelButtonBackgroundColor(int i11) {
        int i12 = getDeviceData + R.styleable.AppCompatTheme_windowActionBar;
        getSDKAppID = i12 % 128;
        if (i12 % 2 != 0) {
            this.AuthenticationRequestParameters.setBackgroundColor(i11);
        } else {
            this.AuthenticationRequestParameters.setBackgroundColor(i11);
            int i13 = 61 / 0;
        }
    }

    public final void setCancelButtonText(String str) {
        int i11 = getDeviceData;
        int i12 = i11 & 17;
        getSDKAppID = (((i11 | 17) & (~i12)) + (i12 << 1)) % 128;
        this.AuthenticationRequestParameters.setText(str);
        int i13 = getDeviceData;
        getSDKAppID = (((i13 ^ 77) - (~((i13 & 77) << 1))) - 1) % 128;
    }

    public final void setCancelButtonTextColor(int i11) {
        int i12 = getDeviceData;
        int i13 = i12 & 105;
        int i14 = i13 + ((i12 ^ 105) | i13);
        getSDKAppID = i14 % 128;
        if (i14 % 2 == 0) {
            this.AuthenticationRequestParameters.setTextColor(i11);
            throw null;
        }
        this.AuthenticationRequestParameters.setTextColor(i11);
        int i15 = getDeviceData;
        getSDKAppID = (((i15 ^ 59) - (~(-(-((i15 & 59) << 1))))) - 1) % 128;
    }

    public final void setCancelButtonTextTypeface(Typeface typeface) {
        int i11 = getDeviceData;
        int i12 = i11 | R.styleable.AppCompatTheme_windowFixedWidthMinor;
        int i13 = i12 << 1;
        int i14 = -((~(i11 & R.styleable.AppCompatTheme_windowFixedWidthMinor)) & i12);
        getSDKAppID = ((i13 ^ i14) + ((i14 & i13) << 1)) % 128;
        this.AuthenticationRequestParameters.setTypeface(typeface);
        getDeviceData = (getSDKAppID + 109) % 128;
    }

    public final void setTitle(String str) {
        int i11 = getSDKAppID;
        int i12 = (((i11 | 50) << 1) - (i11 ^ 50)) - 1;
        getDeviceData = i12 % 128;
        if (i12 % 2 != 0) {
            this.getSDKTransactionID.setText(str);
            throw null;
        }
        this.getSDKTransactionID.setText(str);
        int i13 = getSDKAppID;
        int i14 = i13 & 63;
        int i15 = -(-((i13 ^ 63) | i14));
        getDeviceData = (((i14 | i15) << 1) - (i15 ^ i14)) % 128;
    }

    public final void setTitleFontSize(Integer num) {
        int i11 = getDeviceData;
        int i12 = i11 & 55;
        int i13 = ((i11 ^ 55) | i12) << 1;
        int i14 = -((i11 | 55) & (~i12));
        getSDKAppID = ((i13 ^ i14) + ((i14 & i13) << 1)) % 128;
        this.getSDKTransactionID.setTextSize(num.intValue());
        int i15 = getDeviceData;
        int i16 = i15 ^ R.styleable.AppCompatTheme_windowFixedWidthMinor;
        int i17 = -(-((i15 & R.styleable.AppCompatTheme_windowFixedWidthMinor) << 1));
        getSDKAppID = (((i16 | i17) << 1) - (i17 ^ i16)) % 128;
    }

    public final void setTitleTextColor(int i11) {
        int i12 = getDeviceData;
        int i13 = i12 & 45;
        int i14 = (i12 | 45) & (~i13);
        int i15 = i13 << 1;
        int i16 = (i14 ^ i15) + ((i14 & i15) << 1);
        getSDKAppID = i16 % 128;
        if (i16 % 2 == 0) {
            this.getSDKTransactionID.setTextColor(i11);
            throw null;
        }
        this.getSDKTransactionID.setTextColor(i11);
        int i17 = getSDKAppID;
        int i18 = ((i17 & 80) + (i17 | 80)) - 1;
        getDeviceData = i18 % 128;
        if (i18 % 2 != 0) {
            int i19 = 13 / 0;
        }
    }

    public final void setTitleTypeface(Typeface typeface) {
        int i11 = getDeviceData;
        int i12 = (i11 & 45) + (i11 | 45);
        getSDKAppID = i12 % 128;
        if (i12 % 2 != 0) {
            this.getSDKTransactionID.setTypeface(typeface);
        } else {
            this.getSDKTransactionID.setTypeface(typeface);
            throw null;
        }
    }

    public final void setToolbarListener(getSDKReferenceNumber getsdkreferencenumber) {
        int i11 = getDeviceData;
        int i12 = (i11 & (-114)) | ((~i11) & R.styleable.AppCompatTheme_toolbarStyle);
        int i13 = -(-((i11 & R.styleable.AppCompatTheme_toolbarStyle) << 1));
        int i14 = (((i12 | i13) << 1) - (i13 ^ i12)) % 128;
        getSDKAppID = i14;
        this.getSDKReferenceNumber = getsdkreferencenumber;
        int i15 = i14 + 19;
        getDeviceData = i15 % 128;
        if (i15 % 2 != 0) {
            throw null;
        }
    }

    public AuthenticationRequestParameters(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AuthenticationRequestParameters(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(context, R.layout.a3ds2_widget_toolbar, this);
        CharSequence charSequenceLoadLabel = getContext().getApplicationInfo().loadLabel(getContext().getPackageManager());
        TextView textView = (TextView) findViewById(R.id.textView_title);
        this.getSDKTransactionID = textView;
        textView.setText(charSequenceLoadLabel);
        Button button = (Button) findViewById(R.id.button_cancel);
        this.AuthenticationRequestParameters = button;
        button.setOnClickListener(this);
    }
}
