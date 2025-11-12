import { Button, StyleSheet, View } from "react-native";
import ChromeTabModule from "../../ChromeTabModule";

export default function HomeScreen() {
  const handleOpenChromeTab = () => {
    ChromeTabModule.openScreen();
  };

  return (
    <View style={styles.container}>
      <Button title="Open Native Module" onPress={handleOpenChromeTab} />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: "center",
    alignItems: "center",
  },
});
