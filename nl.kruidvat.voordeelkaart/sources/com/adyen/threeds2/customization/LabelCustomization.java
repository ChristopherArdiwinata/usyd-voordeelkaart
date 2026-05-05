package com.adyen.threeds2.customization;

import com.adyen.threeds2.exception.InvalidInputException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;

/* JADX INFO: loaded from: classes3.dex */
public final class LabelCustomization extends Customization {
    private String mHeadingTextColorCode;
    private String mHeadingTextFontName;
    private String mInputLabelTextColorCode;
    private String mInputLabelTextFontName;
    private int mHeadingTextFontSize = -1;
    private int mInputLabelTextFontSize = -1;

    public final String getHeadingTextColor() {
        return this.mHeadingTextColorCode;
    }

    public final String getHeadingTextFontName() {
        return this.mHeadingTextFontName;
    }

    public final int getHeadingTextFontSize() {
        return this.mHeadingTextFontSize;
    }

    public final String getInputLabelTextColor() {
        return this.mInputLabelTextColorCode;
    }

    public final String getInputLabelTextFontName() {
        return this.mInputLabelTextFontName;
    }

    public final int getInputLabelTextFontSize() {
        return this.mInputLabelTextFontSize;
    }

    public final void setHeadingTextColor(String str) throws InvalidInputException {
        this.mHeadingTextColorCode = requireHexColorCode(str);
    }

    public final void setHeadingTextFontName(String str) throws InvalidInputException {
        this.mHeadingTextFontName = requireNonEmpty(OTUXParamsKeys.OT_UX_FONT_NAME, str);
    }

    public final void setHeadingTextFontSize(int i11) throws InvalidInputException {
        this.mHeadingTextFontSize = requireNonNegative(OTUXParamsKeys.OT_UX_FONT_SIZE, i11).intValue();
    }

    public final void setInputLabelTextColor(String str) throws InvalidInputException {
        this.mInputLabelTextColorCode = requireHexColorCode(str);
    }

    public final void setInputLabelTextFontName(String str) throws InvalidInputException {
        this.mInputLabelTextFontName = requireNonEmpty(OTUXParamsKeys.OT_UX_FONT_NAME, str);
    }

    public final void setInputLabelTextFontSize(int i11) throws InvalidInputException {
        this.mInputLabelTextFontSize = requireNonNegative(OTUXParamsKeys.OT_UX_FONT_SIZE, i11).intValue();
    }
}
