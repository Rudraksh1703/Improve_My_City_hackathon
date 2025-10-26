import './globals.css'

export const metadata = {
  title: 'Smart City Hero',
  description: 'Scroll expansion hero with complaint form integration',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  )
}
