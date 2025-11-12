import { NativeModules } from 'react-native';

interface ChromeTabModuleInterface {
  openScreen(): void;
}

const { ChromeTabModule } = NativeModules;

export default ChromeTabModule as ChromeTabModuleInterface;
