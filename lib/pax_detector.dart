import 'pax_detector_platform_interface.dart';

class PaxDetector {
  Future<String?> getPlatformVersion() {
    return PaxDetectorPlatform.instance.getPlatformVersion();
  }

  Future<bool> isPaxSdkAvailable() {
    return PaxDetectorPlatform.instance.isPaxSdkAvailable();
  }
}
