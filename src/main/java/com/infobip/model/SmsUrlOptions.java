package com.infobip.model;

import java.util.Objects;

public class SmsUrlOptions {

  private boolean shortenUrl;
  private boolean trackClicks;
  private String trackingUrl;
  private boolean removeProtocol;
  private String customDomain;

  public boolean isShortenUrl() {
    return shortenUrl;
  }

  public void setShortenUrl(boolean shortenUrl) {
    this.shortenUrl = shortenUrl;
  }

  public boolean isTrackClicks() {
    return trackClicks;
  }

  public void setTrackClicks(boolean trackClicks) {
    this.trackClicks = trackClicks;
  }

  public String getTrackingUrl() {
    return trackingUrl;
  }

  public void setTrackingUrl(String trackingUrl) {
    this.trackingUrl = trackingUrl;
  }

  public boolean isRemoveProtocol() {
    return removeProtocol;
  }

  public void setRemoveProtocol(boolean removeProtocol) {
    this.removeProtocol = removeProtocol;
  }

  public String getCustomDomain() {
    return customDomain;
  }

  public void setCustomDomain(String customDomain) {
    this.customDomain = customDomain;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SmsUrlOptions that = (SmsUrlOptions) o;
    return shortenUrl == that.shortenUrl
        && trackClicks == that.trackClicks
        && removeProtocol == that.removeProtocol
        && Objects.equals(trackingUrl, that.trackingUrl)
        && Objects.equals(customDomain, that.customDomain);
  }

  @Override
  public String toString() {
    final StringBuilder sb = new StringBuilder("SmsUrlOptions{");
    sb.append("shortenUrl=").append(shortenUrl);
    sb.append(", trackClicks=").append(trackClicks);
    sb.append(", trackingUrl='").append(trackingUrl).append('\'');
    sb.append(", removeProtocol=").append(removeProtocol);
    sb.append(", customDomain='").append(customDomain).append('\'');
    sb.append('}');
    return sb.toString();
  }

  @Override
  public int hashCode() {
    return Objects.hash(shortenUrl, trackClicks, trackingUrl, removeProtocol, customDomain);
  }
}
